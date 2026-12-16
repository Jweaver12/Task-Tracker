# Task Tracker

## Problem Statement

People often keep track of tasks in several different places, such as calendars, notes, reminder applications, paper lists, and project management tools. Using multiple systems can make it difficult to see what still needs to be completed, which tasks belong to a specific project, and how work is organized.

Task Tracker provides one focused location where authenticated users can organize work into projects and categories, track due dates, update task information, and separate active work from completed work.

The application is designed to provide useful personal task management without requiring the complexity of a larger team project management system. Task Tracker also helps users identify when a due date falls on a United States public holiday so that holiday schedules can be considered while planning work.

## Project Goal

The goal of this project is to create an Enterprise Java web application that allows authenticated users to organize and manage their tasks.

Users can:

- Register and log in using AWS Cognito.
- Log out securely.
- Reset their password through AWS Cognito.
- Create and view projects.
- Create and view categories.
- Create tasks with a name, description, due date, project, and category.
- Edit existing tasks.
- Mark tasks complete.
- Reopen completed tasks.
- Delete tasks.
- View active and completed tasks separately.
- View United States holiday information from Nager.Date.
- Receive a warning when a task due date falls on a United States public holiday.
- Access task data through REST endpoints.

## Technologies

Technologies used in Task Tracker include:

- Java
- Maven
- Hibernate / JPA
- MySQL
- JSP
- JSTL
- Servlets
- JUnit
- Log4J
- Tomcat
- Jersey / JAX-RS
- JSON
- Git and GitHub
- AWS Elastic Beanstalk
- AWS RDS
- AWS Cognito
- Nager.Date API

## External Web Service

Task Tracker consumes the Nager.Date public holiday API using Java.

The application provides a United States Holidays page that retrieves holiday information and displays the holiday date and name.

Holiday information is also integrated directly into task management. When the due date of a task matches a United States public holiday returned by Nager.Date, the Tasks page displays a warning on that task card with the name of the holiday.

For example:

```text
Due: 2026-12-25

⚠ This task is due on Christmas Day.
```

If Nager.Date is temporarily unavailable, Task Tracker continues displaying the user's tasks normally. The API error is logged and the user is notified that holiday warning information is temporarily unavailable.

Nager.Date:

https://date.nager.at/

This integration demonstrates consuming an external REST API using Java and applying the returned data to the main functionality of the application.

## User Stories

### Authentication

- As a new user, I want to create an account so that I can save my own task information.
- As a returning user, I want to log in so that I can access my tasks.
- As a user, I want to log out so that my account remains secure.
- As a user, I want to reset my password if I forget it so that I can regain access to my account.

### Projects and Categories

- As a user, I want to create a project so that I can group related tasks.
- As a user, I want to view my projects so that I can see how my work is organized.
- As a user, I want to assign a task to a project so that related tasks stay together.
- As a user, I want to assign a category to a task so that I can organize tasks by type.
- As a user, I want duplicate category names prevented so that the category list remains organized.

### Tasks

- As a user, I want to add a task so that I can keep track of work that needs to be completed.
- As a user, I want to give a task a description so that I know what needs to be done.
- As a user, I want to add a due date to a task so that I know when it should be completed.
- As a user, I want to edit a task so that I can update its information.
- As a user, I want to delete a task that I no longer need.
- As a user, I want to mark a task as complete so that I can track my progress.
- As a user, I want to reopen a completed task if more work is needed.
- As a user, I want to view active and completed tasks separately so that I can focus on unfinished work.

### External API

- As a user, I want to view United States holidays so that I can consider upcoming holidays when planning my tasks and due dates.
- As a user, I want to receive a warning when a task is due on a public holiday so that I can adjust my planning if necessary.

## Future User Stories

The following ideas were identified during the original project planning but are not part of the completed MVP:

- As a user, I want to filter tasks by project or category so that I can quickly find specific work.
- As a user, I want to sort tasks by due date so that upcoming work appears first.
- As a user, I want to assign a priority to a task so that I can identify important work quickly.

## Database Relationships

Task Tracker uses multiple one-to-many relationships.

### User to Project

One user can have many projects.

```text
User
   |
   | One-to-Many
   v
Project
```

### User to Task

One user can have many tasks.

```text
User
   |
   | One-to-Many
   v
Task
```

### Project to Task

One project can contain many tasks.

```text
Project
   |
   | One-to-Many
   v
Task
```

### Category to Task

One category can be assigned to many tasks.

```text
Category
   |
   | One-to-Many
   v
Task
```

Categories are shared organizational labels while projects and tasks belong to the authenticated user.

## Application Architecture

Task Tracker follows a layered application structure.

### Entity Layer

Entity classes represent database information and Hibernate relationships.

Main entities:

- User
- Project
- Category
- Task

The `User` entity maintains relationships to the user's projects and tasks and provides helper methods for locating an owned project or task by ID.

### Persistence Layer

The application uses Hibernate and JPA for database access.

`GenericDao` provides common database operations such as:

- Insert
- Retrieve by ID
- Update
- Delete
- Retrieve all records
- Retrieve a record using a matching property

`HolidayDao` handles communication with the Nager.Date API.

### Controller Layer

Servlet controllers handle browser requests, validate user input, interact with entities and DAOs, log important application events, and forward users to JSP pages.

Main controllers include:

- Authentication
- Task viewing
- Task creation and editing
- Task completion and reopening
- Task deletion
- Project management
- Category management
- Holiday information

### View Layer

JSP and JSTL are used to display application information while keeping Java business logic out of the view.

The interface includes:

- Dashboard
- Task list
- Task form
- Project management
- Category management
- United States Holidays
- Custom error pages

A reusable JSP fragment is used for task cards to reduce duplicated markup between active and completed tasks.

### Authentication

AWS Cognito provides third party authentication.

After Cognito authenticates the user, Task Tracker retrieves the matching `User` entity from the database. If the user does not already exist in the application database, a new User record is created.

The complete `User` object is then stored in the HTTP session.

This allows Task Tracker to use Hibernate relationships to access projects and tasks belonging to the authenticated user.

### External API

`HolidayDao` consumes the Nager.Date API.

Holiday data is used in two places:

1. The Holidays page displays United States holiday information.
2. The Tasks page compares task due dates against returned holidays and warns the user when a task falls on a public holiday.

Holiday API configuration is stored in a properties file rather than being hard coded throughout the Java source.

### REST Service

Task Tracker provides REST endpoints using Jersey and JAX-RS.

The REST service uses `GenericDao<Task>` for database access and returns task information as JSON.

## REST Endpoints

### Get All Tasks

```text
GET /services/tasks
```

Returns all available tasks as JSON.

### Get One Task

```text
GET /services/tasks/{id}
```

Returns one task using its database ID.

If the requested task does not exist:

```text
HTTP 404
```

Unexpected database or application failures are logged and return:

```text
HTTP 500
```

## Application Flow

1. A new user registers or an existing user logs in through AWS Cognito.
2. The authenticated user reaches the Task Tracker dashboard.
3. The user can create projects and categories.
4. The user can create a task with a name, description, due date, project, and category.
5. The task appears under Active Tasks.
6. Task Tracker compares the due date to United States holiday data from Nager.Date.
7. If the due date falls on a public holiday, a warning appears on the task card.
8. The user can edit, complete, reopen, or delete the task.
9. Completed tasks appear separately from active tasks.
10. The user can view United States holiday information on the Holidays page.
11. The user can log out when finished.

## Screen Design

The original screen designs and application flow are documented in:

[Task Tracker Wireframes](docs/wireframes.md)

## Database Design

The database relationships are documented in:

[Task Tracker ERD](docs/erd.md)

## Testing

The project includes JUnit tests for database persistence, entity relationships, DAO functionality, and supporting application behavior.

Current automated test result:

```text
24 tests passing
0 failures
0 errors
```

Final testing included:

- User retrieval
- User property lookup
- User project lookup
- User task lookup
- Project CRUD
- Category CRUD
- Task CRUD
- Task relationship persistence
- Task description updates
- Task due date updates
- Task completion updates
- Cascade and relationship behavior
- AWS Cognito login
- AWS Cognito logout
- New user registration
- User specific project and task data
- Project creation
- Category creation
- Duplicate category validation
- Case insensitive duplicate category validation
- Task creation
- Task display
- Task editing
- Task completion
- Task reopening
- Task deletion
- Nager.Date holiday retrieval
- Task holiday warnings
- REST retrieval of all tasks
- REST retrieval of one task by ID
- REST 404 behavior for a missing task
- Custom 404 error handling
- AWS deployment behavior

Automated persistence tests use a separate local test Hibernate configuration so that tests do not modify the AWS production database.

## Error Handling

Task Tracker includes custom error pages for:

- 404 Page Not Found
- 500 Internal Server Error

Controllers validate submitted information and provide useful messages when input is missing or invalid.

Task create, update, delete, and completion operations include logging and error handling.

The Nager.Date integration handles:

- Interrupted requests
- HTTP/API failures
- Empty API responses
- Unexpected errors

If holiday information cannot be loaded, normal Task Tracker functionality remains available.

The REST service returns:

- HTTP 404 when a requested task does not exist
- HTTP 500 when an unexpected database or service failure occurs

The application uses Log4J for application logging and does not use `System.out.println` or `printStackTrace` for application error reporting.

## Project Plan and Development Progress

### Planning and Design

- Defined the application problem.
- Created MVP and future user stories.
- Created wireframes.
- Created the database ERD.
- Planned database relationships.
- Selected required technologies.
- Planned authentication and external API integration.

### Database and Hibernate

- Created User, Project, Category, and Task entities.
- Configured Hibernate relationships.
- Implemented database access using Generic DAO.
- Added DAO unit tests.
- Added Log4J logging.
- Added user helper methods for retrieving owned projects and tasks.

### Authentication

- Configured AWS Cognito.
- Implemented registration and login.
- Implemented logout.
- Connected authenticated Cognito users to Task Tracker users.
- Stored the complete User entity in the HTTP session.
- Verified separate user data using an additional Cognito account.

### External API

- Researched and selected Nager.Date.
- Created Java code to retrieve United States holiday information.
- Added a Holidays page.
- Added API error handling.
- Moved API configuration into a properties file.
- Integrated Nager.Date directly into task planning.
- Added warnings when a task due date falls on a public holiday.

### REST Service

- Added Jersey and JAX-RS.
- Added `/services/tasks`.
- Added `/services/tasks/{id}`.
- Added JSON responses.
- Added 404 handling for nonexistent tasks.
- Added logging and 500 handling for unexpected failures.
- Tested REST endpoints on AWS.

### User Interface and CRUD

- Added a responsive interface.
- Added project management.
- Added category management.
- Added duplicate category validation.
- Added task creation.
- Added task editing.
- Added task completion and reopening.
- Added task deletion.
- Added active and completed task views.
- Added holiday due date warnings.
- Added custom error pages.
- Reduced repeated task card markup using a reusable JSP fragment.

### Testing and Review

- Completed automated JUnit testing.
- Completed manual application testing.
- Completed design and code reviews.
- Reviewed peer and instructor feedback.
- Refactored `TaskForm` into smaller responsibilities.
- Moved repeated project and task lookup logic into the `User` entity.
- Improved controller JavaDoc.
- Improved controller logging and error handling.
- Improved REST error handling.
- Improved Nager.Date error handling.
- Added additional unit tests.
- Increased the automated test suite from 22 to 24 passing tests.
- Reviewed the project for `System.out`, `printStackTrace`, TODO comments, and JSP scriptlets.
- Regenerated final HTML JavaDoc after the final source changes.

## Deployment

Task Tracker is deployed using:

- AWS Elastic Beanstalk
- AWS RDS
- AWS Cognito

The final application WAR is deployed to Elastic Beanstalk and connects to the AWS RDS MySQL database.

The final deployed version was manually tested using the production AWS environment.

## Demo Video

[Demo Video.](https://docs.google.com/videos/d/1BRE83UVVTrwyKU9ELw74quEsqy-FwCCA5TnFtw3p-nM/play?usp=sharing)

## JavaDoc

Final HTML JavaDoc documentation is included in:

```text
docs/javadocs/
```

The JavaDoc home page is:

```text
docs/javadocs/index.html
```

## Final Project Status

The completed Task Tracker includes:

- Authentication with AWS Cognito
- User specific data
- Hibernate / JPA database access
- Multiple one-to-many relationships
- Full task CRUD functionality
- Project and category management
- Input validation
- Duplicate category prevention
- Log4J logging
- JUnit testing
- External API consumption using Java
- Meaningful Nager.Date task integration
- REST endpoints
- REST error handling
- Custom application error pages
- Responsive JSP interface
- AWS Elastic Beanstalk deployment
- AWS RDS database hosting
- HTML JavaDoc
- Git and GitHub version control
