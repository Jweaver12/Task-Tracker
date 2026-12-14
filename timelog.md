# Enterprise Java Time Log

This log documents time spent on weekly Enterprise Java coursework, exercises, the individual project, team project work, reviews, troubleshooting, and related course work.

Time totals are approximate and include development, testing, troubleshooting, documentation, and review time.

## Week 1

### Work Completed

- Set up the Enterprise Java development environment.
- Verified Git and GitHub access.
- Configured IntelliJ IDEA.
- Installed and configured Tomcat.
- Installed and configured MySQL.
- Completed the first Maven web application exercise.
- Practiced using Maven to build and run the application.
- Began planning the Task Tracker individual project.
- Created the initial Task Tracker repository and project idea.

### Time Spent

**Total: 8 hours 20 minutes**

---

## Week 2

### Work Completed

- Completed the User Display exercise.
- Created and configured the sample MySQL database.
- Troubleshot the database connection and SQL table name issue.
- Added user information including date of birth and calculated age.
- Added last name search functionality.
- Used JSP Expression Language and JSTL.
- Added the PropertiesLoader utility.
- Practiced Git and GitHub using the shared student repository.
- Created the Task Tracker Maven project.
- Added the initial Task Tracker README and project planning information.

### Time Spent

**Total: 9 hours 45 minutes**

---

## Week 3

### Work Completed

- Practiced unit testing with JUnit.
- Completed the ListTest exercise.
- Completed the Inverse Captcha exercise.
- Added Log4J logging.
- Read puzzle input from a file.
- Tested expected captcha results and missing file behavior.
- Used IntelliJ code coverage to review test coverage.
- Reviewed instructor feedback from previous weeks.
- Continued planning the Task Tracker individual project.

### Time Spent

**Total: 8 hours 10 minutes**

---

## Week 4

### Work Completed

- Created and configured the BookSeller database.
- Practiced Hibernate entity mapping with the Book entity.
- Implemented BookDao CRUD operations.
- Created BookDao unit tests.
- Configured Hibernate and Log4J.
- Reached 100% BookDao class, method, line, and branch coverage.
- Completed the initial Task Tracker Checkpoint 1.
- Added the Task Tracker problem statement.
- Added MVP and future user stories.
- Created the initial project plan.
- Created the initial screen design and application flow.
- Submitted Checkpoint 1 for instructor review.

### Time Spent

**Total: 10 hours 20 minutes**

---

## Week 5

### Work Completed

- Practiced Hibernate One to Many relationships.
- Created the Author entity.
- Updated Book to use an Author entity instead of an author String.
- Configured the Author to Book relationship with Hibernate.
- Created AuthorDao CRUD operations.
- Added AuthorDao unit tests.
- Updated BookDao unit tests for the new relationship.
- Updated the test database reset script.
- Added equals() and hashCode() methods to Hibernate entities.
- Tested inserting associated records.
- Tested cascade deletion of associated records.
- Ran BookDao and AuthorDao tests together.
- Reached full DAO test coverage.
- Practiced making smaller atomic Git commits based on instructor feedback.

### Time Spent

**Total: 10 hours 40 minutes**

---

## Week 6

### Work Completed

- Reviewed instructor feedback for Task Tracker Checkpoint 1.
- Expanded the Task Tracker problem statement to better explain the problem the application solves.
- Expanded user stories to include authentication requirements.
- Added multiple planned One to Many relationships.
- Added the required external API feature to the project plan.
- Added planned technologies to the README.
- Expanded the project plan into more detailed development tasks.
- Created separate low fidelity wireframes for the application.
- Linked the wireframes from the README.
- Created the Task Tracker database ERD.
- Updated the application flow.
- Updated the Enterprise Java time log.
- Worked through the Week 6 AWS deployment exercise.
- Prepared the Task Tracker project for peer review.
- Completed peer review work and reviewed feedback for future project changes.

### Time Spent

**Total: 9 hours 10 minutes**

---

## Week 7

### Work Completed

- Added Hibernate dependencies to Task Tracker.
- Created the User, Project, Category, and Task Hibernate entities.
- Configured Hibernate mappings.
- Created the GenericDao for database CRUD operations.
- Added Log4J logging.
- Created DAO unit tests.
- Created and updated SQL test data.
- Added relationships between User, Project, Category, and Task.
- Added the User to Task relationship after reviewing entity design.
- Updated the GenericDao to use the Criteria API.
- Troubleshot entity relationships and Hibernate test behavior.
- Updated tests based on relationship changes.
- Addressed feedback related to the project database design.
- Added AWS Cognito authentication.
- Configured login and authentication callback handling.
- Tested authentication behavior.

### Time Spent

**Total: 12 hours 30 minutes**

---

## Week 8

### Work Completed

- Continued development of the Task Tracker individual project.
- Researched and selected Nager.Date for the external web service requirement.
- Added Java code to consume the Nager.Date API.
- Created the Holiday model and HolidayDao.
- Parsed external API results into Java objects.
- Tested retrieving United States holiday information.
- Continued preparing the application for Checkpoint 3.
- Reviewed authentication and deployment configuration.
- Troubleshot application configuration and integration issues.
- Continued testing the application with Hibernate and the external API.

### Time Spent

**Total: 9 hours 30 minutes**

---

## Week 9

### Work Completed

- Completed Individual Project Checkpoint 3 work.
- Continued AWS and application deployment preparation.
- Added Jersey and JAX RS support to Task Tracker.
- Created the REST application configuration.
- Created a REST service using the existing Task DAO.
- Added an endpoint to retrieve all tasks.
- Added the extra challenge endpoint to retrieve one task by ID.
- Tested REST responses as JSON.
- Worked with standalone Tomcat and WAR deployment.
- Troubleshot local Tomcat deployment and 404 errors.
- Verified the Task Tracker application could be packaged successfully.
- Submitted the Week 9 REST service work for review.

### Time Spent

**Total: 11 hours 15 minutes**

---

## Week 10

### Work Completed

- Began the Enterprise Java team project.
- Worked with the team to select the Movie Night API project.
- Helped define the team project problem statement and scope.
- Worked on the team resume and team charter.
- Defined communication expectations and team ground rules.
- Helped create the project plan and identify required resources and operations.
- Divided entity and service responsibilities between team members.
- Took responsibility for the Vote portion of the application.
- Reviewed the Movie, MovieNight, and Vote relationship design.
- Created branches and practiced the team Git and pull request workflow.
- Participated in team check ins and code discussions.

### Time Spent

**Total: 9 hours 45 minutes**

---

## Week 11

### Work Completed

- Created the Vote entity for the Movie Night API.
- Updated the MovieNight relationship to support votes.
- Created the Vote DAO.
- Created Vote DAO tests.
- Tested Vote database operations.
- Worked through relationship changes that affected multiple team members.
- Used separate Git branches to prevent unfinished code from affecting main.
- Created and reviewed pull requests.
- Coordinated changes with teammates before merging.
- Continued REST service planning for voting.
- Reviewed team project feedback and adjusted code when needed.
- Continued testing database connectivity and application configuration.

### Time Spent

**Total: 12 hours 30 minutes**

---

## Week 12

### Work Completed

- Created VoteService REST endpoints.
- Added validation for vote requests.
- Added vote result and winner calculation logic.
- Refactored complex vote logic out of VoteService.
- Created VoteCalculator so voting logic could be tested independently.
- Created VoteCalculator unit tests.
- Tested vote counting, a single winner, ties, and no vote situations.
- Updated VoteService after review feedback.
- Added VoteService to the REST application configuration.
- Participated in pull request reviews and merges.
- Assisted with testing the application against AWS RDS.
- Tested deployed REST endpoints.
- Reviewed API documentation.
- Worked with the team on AWS Elastic Beanstalk deployment.
- Helped prepare the final team project presentation.
- Recorded and reviewed presentation material.
- Participated in team project peer review and discussion.

### Time Spent

**Total: 13 hours**

---

## Week 13

### Work Completed

- Reviewed final team project feedback and completed remaining team project review work.
- Returned focus to the Task Tracker individual project after completing the team project.
- Reviewed the Individual Project final assessment requirements and grading expectations.
- Reviewed instructor recommendations for final project cleanup and improvement.
- Audited the existing Task Tracker project to determine which requirements were already complete.
- Reviewed the current Hibernate entities, relationships, DAO classes, unit tests, authentication, external API integration, and REST service.
- Reviewed the current JSP pages and application flow.
- Identified missing user interface and CRUD functionality needed for the final MVP.
- Planned the final Tasks, Projects, Categories, and Holidays pages.
- Planned how tasks would be created, edited, completed, reopened, and deleted.
- Reviewed how the authenticated Cognito user should connect to the application User entity.
- Planned the change from storing only the authenticated username to storing the complete User object in the HTTP session.
- Reviewed instructor feedback about using Hibernate entity relationships instead of repeatedly querying the database for a user's data.
- Planned task ownership checks so users could only modify their own tasks.
- Planned custom 404 and 500 error handling.
- Reviewed the need to remove outdated TODO comments and check for `System.out`, `printStackTrace`, and JSP scriptlets.
- Reviewed the README and identified outdated references to the originally planned Google Calendar API.
- Planned the final testing process, including automated tests, local Tomcat testing, Cognito testing, CRUD testing, REST testing, and AWS deployment.
- Created the `Final-MVP` branch to keep final project changes separate and safe.

### Time Spent

**Total: 8 hours 45 minutes**

---

## Week 14

### Work Completed

- Updated GenericDao to retrieve an entity using a matching property.
- Added a unit test for the new GenericDao property lookup.
- Updated Cognito authentication to connect the authenticated username to a complete User entity.
- Stored the complete User object in the HTTP session.
- Updated User relationships so associated projects and tasks remain available to the application.
- Updated ViewTasks to use the authenticated user's task relationship instead of loading all tasks.
- Added project creation and viewing.
- Added category creation and viewing.
- Added task creation and editing.
- Added task completion and reopening.
- Added task deletion and ownership checks.
- Added project and category selection to the task form.
- Created the updated Task Tracker dashboard.
- Added and styled the Projects, Categories, Tasks, Task Form, and Holidays pages.
- Added responsive CSS styling.
- Added custom 404 and 500 error pages.
- Updated `web.xml` error handling.
- Separated the local test Hibernate configuration from the AWS production database configuration.
- Troubleshot failing tests caused by Hibernate connecting to the wrong database.
- Ran the full Maven test suite with **22 tests passing**.
- Built and deployed the WAR to standalone Tomcat.
- Troubleshot the local Cognito callback configuration.
- Successfully tested local authentication and logout.
- Manually tested project creation and category creation.
- Manually tested task creation, viewing, editing, completion, reopening, and deletion.
- Successfully tested the Nager.Date holiday integration.
- Successfully tested both REST task endpoints.
- Successfully tested the custom 404 page.
- Reviewed the source for `System.out`, `printStackTrace`, TODO comments, and JSP scriptlets.
- Removed outdated TODO comments.
- Updated the README to match the completed application.
- Updated the Enterprise Java time log.
- Generated the HTML JavaDoc documentation.
- Performed the final Maven clean, test, and package build.
- Confirmed all **22 automated tests passed** after the final changes.
- Merged the final project branch into `main`.
- Built and deployed the final WAR to AWS Elastic Beanstalk.
- Troubleshot and corrected the AWS Cognito production callback configuration.
- Verified authentication and logout on the deployed AWS application.
- Registered and tested a second Cognito account to verify new user creation and user specific data.
- Verified that projects and tasks remain associated with the authenticated user.
- Tested project, category, and task functionality on the deployed AWS application.
- Verified task creation, editing, completion, reopening, and deletion on AWS.
- Verified the Nager.Date holiday integration on AWS.
- Verified the REST task endpoints on AWS.
- Verified the custom 404 page on AWS.
- Installed and configured MySQL Workbench to connect to the AWS RDS database.
- Reviewed and removed unused duplicate category records from the AWS database.
- Added validation to prevent duplicate category names.
- Added case insensitive duplicate checking so names such as `Personal` and `personal` cannot both be created.
- Rebuilt and redeployed the WAR after adding duplicate category validation.
- Verified duplicate category prevention on the deployed AWS application.
- Performed final application testing and confirmed the project was ready for peer review.

### Remaining Final Work

- Complete the final peer review process and address useful feedback.
- Record the final demonstration video.
- Add the demonstration video link to the README.
- Complete the final assessment submission requirements.

### Time Spent

**Total: 12 hours 45 minutes**

**Total Time Logged So Far**
- **146 hours 25 minutes**

---

## Week 15

### Work Completed

- Completed the final Design/Code Review with Esteban.
- Reviewed Esteban's Task Tracker feedback.
- Reviewed Paula's additional instructor feedback from the final code review.
- Compared the review feedback against the individual project rubric and final presentation requirements.
- Identified final code cleanup and error handling improvements.
- Refactored project and task lookup logic into the User entity.
- Added `getProjectById()` to User.
- Added `getTaskById()` to User.
- Refactored TaskForm into smaller methods with clearer responsibilities.
- Cleaned unnecessary vertical spacing and improved source readability.
- Updated TaskForm to use User relationship helper methods.
- Improved task create and update logging.
- Added user friendly handling for task save failures.
- Updated DeleteTask to use the User task lookup helper.
- Improved task deletion logging and error handling.
- Updated ToggleTaskComplete to use the User task lookup helper.
- Improved task completion and reopening logging and error handling.
- Moved Nager.Date configuration into `holiday.properties`.
- Improved HolidayDao API response handling.
- Added handling for unsuccessful HTTP responses from Nager.Date.
- Added handling for empty holiday API responses.
- Added a helper for matching holiday names to holiday dates.
- Improved Holidays controller exception handling.
- Added logging for interrupted, unavailable, and unexpected holiday API failures.
- Integrated Nager.Date directly into the Task Tracker task workflow.
- Added holiday checks for task due dates.
- Added visible warnings when a task due date matches a United States public holiday.
- Verified a Christmas Day task displays the correct holiday warning.
- Verified a New Year's Day task displays the correct holiday warning.
- Confirmed normal task due dates do not receive holiday warnings.
- Added graceful behavior so tasks continue loading when holiday information is unavailable.
- Improved REST task service error handling.
- Added logging for REST database and unexpected application failures.
- Added HTTP 500 responses for REST failures.
- Preserved HTTP 404 handling for nonexistent task IDs.
- Improved JavaDoc on updated controllers and supporting classes.
- Improved Categories controller documentation and error handling.
- Improved Projects controller documentation and error handling.
- Added additional User relationship tests.
- Improved the Task update test to verify description, due date, and completion status changes.
- Increased the automated test suite from **22 tests to 24 tests**.
- Ran Maven clean and test successfully with **24 tests passing, 0 failures, and 0 errors**.
- Packaged the final WAR successfully.
- Refactored repeated active and completed task card JSP markup into a reusable JSP fragment.
- Improved handling of empty holiday data on the Holidays page.
- Updated the Task form to explain holiday due date warnings.
- Added styling for holiday warnings.
- Deployed the final polish WAR to AWS Elastic Beanstalk.
- Verified Cognito authentication on the updated AWS deployment.
- Verified project and category functionality.
- Verified duplicate category prevention remained functional.
- Verified task creation, editing, completion, reopening, and deletion.
- Verified Nager.Date holiday retrieval.
- Verified the new task holiday warning integration on AWS.
- Verified REST retrieval of all tasks.
- Verified REST retrieval of individual tasks.
- Verified missing task IDs return the expected REST 404 response.
- Regenerated final HTML JavaDoc after the review changes.
- Updated the README to reflect the completed project and final API integration.
- Updated the Enterprise Java time log for final project work.

### Remaining Final Work

- Capture final code coverage results.
- Record the final application demonstration.
- Add the demonstration video link to the README.
- Complete the final presentation.
- Post the final presentation.
- Open the final Task Tracker ready for review issue and tag the instructor.
- Complete remaining final submission requirements.

### Time Spent

**Total: 5 hours 30 minutes**

**Total Time Logged So Far**
- **151 hours 55 minutes**