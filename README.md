# Task Tracker

## Problem Statement

People often keep track of tasks in several different places, such as calendars, notes, reminder applications, paper lists, and project management tools. Using multiple systems can make it difficult to see what still needs to be completed, which tasks belong to a specific project, and how work is organized.

Task Tracker provides one focused location where authenticated users can organize work into projects and categories, track due dates, update task information, and separate active work from completed work. The goal is to provide useful task management features without requiring the complexity of a larger team project management system.

## Project Goal

The goal of this project is to create an Enterprise Java web application that allows authenticated users to organize and manage their tasks.

Users can:

- Log in and log out using AWS Cognito.
- Create and view projects.
- Create and view categories.
- Create tasks with a name, description, due date, project, and category.
- Edit existing tasks.
- Mark tasks complete or reopen completed tasks.
- Delete tasks.
- View active and completed tasks separately.
- View United States holiday information from an external API.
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

Task Tracker consumes the Nager.Date public API.

The application provides a United States Holidays page that retrieves holiday information for the current year and displays the holiday date and name.

Nager.Date:

https://date.nager.at/

This feature demonstrates consuming an external REST API using Java.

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

## Future User Stories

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

## Application Architecture

Task Tracker follows a layered structure.

### Entity Layer

Entity classes represent database information and Hibernate relationships.

Main entities:

- User
- Project
- Category
- Task

### Persistence Layer

The application uses Hibernate and JPA for database access.

`GenericDao` provides database operations such as:

- Insert
- Retrieve
- Update
- Delete
- Retrieve all records
- Retrieve a record by a matching property

### Controller Layer

Servlet controllers handle browser requests, validate user input, interact with entities and DAOs, and forward users to JSP pages.

### View Layer

JSP and JSTL are used to display application information.

The interface includes:

- Dashboard
- Task list
- Task form
- Project management
- Category management
- United States Holidays
- Custom error pages

### Authentication

AWS Cognito provides user authentication.

After authentication, the application retrieves the matching `User` entity and stores the complete user object in the HTTP session. This allows the application to access the user's associated projects and tasks through Hibernate relationships.

### External API

`HolidayDao` consumes the Nager.Date API and provides holiday data to the application.

### REST Service

Task Tracker also provides REST endpoints using Jersey and JAX-RS.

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

If the requested task does not exist, the service returns a task not found response.

## Application Flow

1. A new user creates an account or an existing user logs in through AWS Cognito.
2. The authenticated user reaches the Task Tracker dashboard.
3. The user can create projects and categories.
4. The user can create a task with a name, description, due date, project, and category.
5. The new task appears under Active Tasks.
6. The user can edit, complete, reopen, or delete the task.
7. Completed tasks appear separately from active tasks.
8. The user can view United States holiday information retrieved from Nager.Date.
9. The user can log out when finished.

## Screen Design

The original screen designs and application flow are documented in:

[Task Tracker Wireframes](docs/wireframes.md)

## Database Design

The database relationships are documented in:

[Task Tracker ERD](docs/erd.md)

## Testing

The project includes JUnit tests for the persistence layer.

Current automated test result:

```text
22 tests passing
```

The final application was also manually tested for:

- AWS Cognito login
- Logout
- Project creation
- Category creation
- Task creation
- Task display
- Task editing
- Task completion
- Task reopening
- Task deletion
- Nager.Date holiday retrieval
- REST retrieval of all tasks
- REST retrieval of one task by ID
- Custom 404 error handling

## Error Handling

Task Tracker includes custom error pages for:

- 404 Page Not Found
- 500 Internal Server Error

The application uses Log4J for application logging and does not use `System.out` or `printStackTrace` for application error reporting.

## Project Plan and Development Progress

### Planning and Design

- Defined the application problem.
- Created MVP and future user stories.
- Created wireframes.
- Created the database ERD.
- Planned database relationships.
- Selected required technologies.

### Database and Hibernate

- Created User, Project, Category, and Task entities.
- Configured Hibernate relationships.
- Implemented database access using Generic DAO.
- Added DAO unit tests.
- Added Log4J logging.

### Authentication

- Configured AWS Cognito.
- Implemented authentication.
- Connected authenticated Cognito users to Task Tracker users.
- Stored the complete User entity in the HTTP session.

### External API

- Integrated Nager.Date.
- Created Java code to retrieve United States holiday information.
- Added a holiday page to the user interface.

### REST Service

- Added Jersey and JAX-RS.
- Added `/services/tasks`.
- Added `/services/tasks/{id}`.
- Tested JSON responses.

### User Interface and CRUD

- Added a responsive interface.
- Added project management.
- Added category management.
- Added task creation.
- Added task editing.
- Added task completion and reopening.
- Added task deletion.
- Added active and completed task views.
- Added custom error pages.

### Testing and Review

- Completed automated JUnit testing.
- Completed manual application testing.
- Completed peer and instructor review checkpoints.
- Made revisions based on feedback.
- Reviewed the project for `System.out`, `printStackTrace`, TODO comments, and JSP scriptlets.

## Deployment

Task Tracker is designed for deployment using:

- AWS Elastic Beanstalk
- AWS RDS
- AWS Cognito

The final application WAR is deployed to Elastic Beanstalk and connects to the AWS RDS MySQL database.

## Demo Video

A link to the final application demonstration will be added after the final recording.

## JavaDoc

HTML JavaDoc documentation will be generated from the final source code and included with the project documentation.