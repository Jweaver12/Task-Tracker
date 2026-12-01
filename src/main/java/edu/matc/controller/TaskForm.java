package edu.matc.controller;

import edu.matc.entity.Category;
import edu.matc.entity.Project;
import edu.matc.entity.Task;
import edu.matc.entity.User;
import edu.matc.persistence.GenericDao;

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
 * Displays and processes the add/edit task form.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/taskForm")
public class TaskForm extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        String idValue =
                request.getParameter("id");

        if (idValue != null
                && !idValue.isBlank()) {

            try {
                int id =
                        Integer.parseInt(idValue);

                Task task =
                        findTaskById(user, id);

                if (task == null) {
                    response.sendRedirect(
                            request.getContextPath()
                                    + "/tasks");
                    return;
                }

                request.setAttribute(
                        "task",
                        task);

            } catch (NumberFormatException exception) {

                response.sendRedirect(
                        request.getContextPath()
                                + "/tasks");

                return;
            }
        }

        loadCategories(request);
        forwardToForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        String name =
                request.getParameter("name");

        String description =
                request.getParameter("description");

        String dueDateValue =
                request.getParameter("dueDate");

        String projectIdValue =
                request.getParameter("projectId");

        String categoryIdValue =
                request.getParameter("categoryId");

        String taskIdValue =
                request.getParameter("id");

        if (name == null || name.isBlank()
                || dueDateValue == null
                || dueDateValue.isBlank()
                || projectIdValue == null
                || projectIdValue.isBlank()
                || categoryIdValue == null
                || categoryIdValue.isBlank()) {

            request.setAttribute(
                    "error",
                    "Task name, due date, project, and category are required.");

            loadCategories(request);
            forwardToForm(request, response);

            return;
        }

        try {
            LocalDate dueDate =
                    LocalDate.parse(dueDateValue);

            int projectId =
                    Integer.parseInt(projectIdValue);

            int categoryId =
                    Integer.parseInt(categoryIdValue);

            Project project =
                    findProjectById(
                            user,
                            projectId);

            GenericDao<Category> categoryDao =
                    new GenericDao<>(Category.class);

            Category category =
                    categoryDao.getById(categoryId);

            if (project == null
                    || category == null) {

                request.setAttribute(
                        "error",
                        "Please select a valid project and category.");

                loadCategories(request);
                forwardToForm(request, response);

                return;
            }

            GenericDao<Task> taskDao =
                    new GenericDao<>(Task.class);

            if (taskIdValue == null
                    || taskIdValue.isBlank()) {

                Task task =
                        new Task(
                                name.trim(),
                                description == null
                                        ? ""
                                        : description.trim(),
                                dueDate,
                                false,
                                project,
                                category);

                task.setUser(user);

                int id =
                        taskDao.insert(task);

                task.setId(id);

                user.getTasks().add(task);

            } else {

                int taskId =
                        Integer.parseInt(taskIdValue);

                Task task =
                        findTaskById(
                                user,
                                taskId);

                if (task == null) {
                    response.sendRedirect(
                            request.getContextPath()
                                    + "/tasks");

                    return;
                }

                task.setName(name.trim());

                task.setDescription(
                        description == null
                                ? ""
                                : description.trim());

                task.setDueDate(dueDate);
                task.setProject(project);
                task.setCategory(category);

                taskDao.update(task);

                user.setTasks(
                        new HashSet<>(user.getTasks()));
            }

            response.sendRedirect(
                    request.getContextPath()
                            + "/tasks");

        } catch (NumberFormatException
                 | DateTimeParseException exception) {

            request.setAttribute(
                    "error",
                    "Please enter valid task information.");

            loadCategories(request);
            forwardToForm(request, response);
        }
    }

    private User getCurrentUser(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        User user =
                (User) request
                        .getSession()
                        .getAttribute("user");

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/logIn");
        }

        return user;
    }

    private Task findTaskById(
            User user,
            int taskId) {

        for (Task task : user.getTasks()) {

            if (task.getId() == taskId) {
                return task;
            }
        }

        return null;
    }

    private Project findProjectById(
            User user,
            int projectId) {

        for (Project project :
                user.getProjects()) {

            if (project.getId() == projectId) {
                return project;
            }
        }

        return null;
    }

    private void loadCategories(
            HttpServletRequest request) {

        GenericDao<Category> categoryDao =
                new GenericDao<>(Category.class);

        request.setAttribute(
                "categories",
                categoryDao.getAll());
    }

    private void forwardToForm(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "/task-form.jsp");

        dispatcher.forward(
                request,
                response);
    }
}