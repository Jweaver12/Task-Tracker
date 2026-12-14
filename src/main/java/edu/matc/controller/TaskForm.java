package edu.matc.controller;

import edu.matc.entity.Category;
import edu.matc.entity.Project;
import edu.matc.entity.Task;
import edu.matc.entity.User;
import edu.matc.persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;

/**
 * Displays and processes the form used to create and edit tasks.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/taskForm")
public class TaskForm extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the task form.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        User user = getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        String idValue = request.getParameter("id");

        if (idValue != null && !idValue.isBlank()) {
            try {
                int id = Integer.parseInt(idValue);
                Task task = user.getTaskById(id);

                if (task == null) {
                    request.getSession().setAttribute(
                            "taskError",
                            "The requested task could not be found.");

                    response.sendRedirect(
                            request.getContextPath() + "/tasks");

                    return;
                }

                request.setAttribute("task", task);

            } catch (NumberFormatException exception) {
                logger.warn("Invalid task id received: {}", idValue);

                response.sendRedirect(
                        request.getContextPath() + "/tasks");

                return;
            }
        }

        loadCategories(request);
        forwardToForm(request, response);
    }

    /**
     * Creates a new task or updates an existing task.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if the request cannot be forwarded
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        User user = getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String dueDateValue = request.getParameter("dueDate");
        String projectIdValue = request.getParameter("projectId");
        String categoryIdValue = request.getParameter("categoryId");
        String taskIdValue = request.getParameter("id");

        if (hasMissingRequiredFields(
                name,
                dueDateValue,
                projectIdValue,
                categoryIdValue)) {

            showFormError(
                    request,
                    response,
                    "Task name, due date, project, and category are required.");

            return;
        }

        try {
            LocalDate dueDate = LocalDate.parse(dueDateValue);
            int projectId = Integer.parseInt(projectIdValue);
            int categoryId = Integer.parseInt(categoryIdValue);

            Project project = user.getProjectById(projectId);

            GenericDao<Category> categoryDao =
                    new GenericDao<>(Category.class);

            Category category = categoryDao.getById(categoryId);

            if (project == null || category == null) {
                showFormError(
                        request,
                        response,
                        "Please select a valid project and category.");

                return;
            }

            GenericDao<Task> taskDao = new GenericDao<>(Task.class);

            if (taskIdValue == null || taskIdValue.isBlank()) {
                createTask(
                        user,
                        taskDao,
                        name,
                        description,
                        dueDate,
                        project,
                        category);

            } else {
                int taskId = Integer.parseInt(taskIdValue);

                if (!updateTask(
                        user,
                        taskDao,
                        taskId,
                        name,
                        description,
                        dueDate,
                        project,
                        category)) {

                    request.getSession().setAttribute(
                            "taskError",
                            "The task could not be found.");

                    response.sendRedirect(
                            request.getContextPath() + "/tasks");

                    return;
                }
            }

            response.sendRedirect(
                    request.getContextPath() + "/tasks");

        } catch (NumberFormatException | DateTimeParseException exception) {
            logger.warn(
                    "Invalid task information submitted by user {}",
                    user.getUsername(),
                    exception);

            showFormError(
                    request,
                    response,
                    "Please enter valid task information.");

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to save task for user {}",
                    user.getUsername(),
                    exception);

            showFormError(
                    request,
                    response,
                    "The task could not be saved right now. Please try again.");
        }
    }

    /**
     * Creates and saves a new task.
     *
     * @param user logged in user
     * @param taskDao task DAO
     * @param name task name
     * @param description task description
     * @param dueDate task due date
     * @param project selected project
     * @param category selected category
     */
    private void createTask(User user,
                            GenericDao<Task> taskDao,
                            String name,
                            String description,
                            LocalDate dueDate,
                            Project project,
                            Category category) {

        Task task = new Task(
                name.trim(),
                cleanDescription(description),
                dueDate,
                false,
                project,
                category);

        task.setUser(user);

        int id = taskDao.insert(task);
        task.setId(id);

        user.getTasks().add(task);

        logger.info(
                "Task {} created for user {}",
                id,
                user.getUsername());
    }

    /**
     * Updates a task owned by the logged in user.
     *
     * @param user logged in user
     * @param taskDao task DAO
     * @param taskId task id
     * @param name task name
     * @param description task description
     * @param dueDate task due date
     * @param project selected project
     * @param category selected category
     * @return true if the task was found and updated
     */
    private boolean updateTask(User user,
                               GenericDao<Task> taskDao,
                               int taskId,
                               String name,
                               String description,
                               LocalDate dueDate,
                               Project project,
                               Category category) {

        Task task = user.getTaskById(taskId);

        if (task == null) {
            logger.warn(
                    "User {} attempted to update unavailable task {}",
                    user.getUsername(),
                    taskId);

            return false;
        }

        task.setName(name.trim());
        task.setDescription(cleanDescription(description));
        task.setDueDate(dueDate);
        task.setProject(project);
        task.setCategory(category);

        taskDao.update(task);

        /*
         * Task uses mutable values in hashCode, so rebuild the set
         * after editing to keep the HashSet consistent.
         */
        user.setTasks(new HashSet<>(user.getTasks()));

        logger.info(
                "Task {} updated for user {}",
                taskId,
                user.getUsername());

        return true;
    }

    /**
     * Checks whether required task values are missing.
     *
     * @param name task name
     * @param dueDate due date
     * @param projectId project id
     * @param categoryId category id
     * @return true when a required value is missing
     */
    private boolean hasMissingRequiredFields(String name,
                                             String dueDate,
                                             String projectId,
                                             String categoryId) {

        return name == null
                || name.isBlank()
                || dueDate == null
                || dueDate.isBlank()
                || projectId == null
                || projectId.isBlank()
                || categoryId == null
                || categoryId.isBlank();
    }

    /**
     * Cleans the optional task description.
     *
     * @param description task description
     * @return trimmed description or an empty string
     */
    private String cleanDescription(String description) {
        return description == null ? "" : description.trim();
    }

    /**
     * Gets the authenticated user.
     *
     * @param request servlet request
     * @param response servlet response
     * @return authenticated user or null
     * @throws IOException if redirecting fails
     */
    private User getCurrentUser(HttpServletRequest request,
                                HttpServletResponse response)
            throws IOException {

        User user =
                (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/logIn");
        }

        return user;
    }

    /**
     * Loads categories used by the task form.
     *
     * @param request servlet request
     */
    private void loadCategories(HttpServletRequest request) {
        GenericDao<Category> categoryDao =
                new GenericDao<>(Category.class);

        request.setAttribute(
                "categories",
                categoryDao.getAll());
    }

    /**
     * Displays a task form validation error.
     *
     * @param request servlet request
     * @param response servlet response
     * @param message error message
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
    private void showFormError(HttpServletRequest request,
                               HttpServletResponse response,
                               String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);

        loadCategories(request);
        forwardToForm(request, response);
    }

    /**
     * Forwards to the task form JSP.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
    private void forwardToForm(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/task-form.jsp");

        dispatcher.forward(request, response);
    }
}