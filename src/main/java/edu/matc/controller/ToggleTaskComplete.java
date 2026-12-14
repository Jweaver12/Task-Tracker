package edu.matc.controller;

import edu.matc.entity.Task;
import edu.matc.entity.User;
import edu.matc.persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashSet;

/**
 * Changes a task between active and completed.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/toggleTask")
public class ToggleTaskComplete extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Toggles the completion status of a task owned by the user.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if the request cannot be processed
     * @throws IOException if redirecting fails
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/logIn");

            return;
        }

        try {
            int id = Integer.parseInt(
                    request.getParameter("id"));

            Task task = user.getTaskById(id);

            if (task != null) {
                boolean originalStatus = task.isCompleted();

                try {
                    task.setCompleted(!originalStatus);

                    GenericDao<Task> taskDao =
                            new GenericDao<>(Task.class);

                    taskDao.update(task);

                    user.setTasks(
                            new HashSet<>(user.getTasks()));

                    logger.info(
                            "Task {} completion changed to {} for user {}",
                            id,
                            task.isCompleted(),
                            user.getUsername());

                } catch (RuntimeException exception) {
                    task.setCompleted(originalStatus);

                    user.setTasks(
                            new HashSet<>(user.getTasks()));

                    throw exception;
                }

            } else {
                logger.warn(
                        "User {} attempted to change unavailable task {}",
                        user.getUsername(),
                        id);
            }

        } catch (NumberFormatException exception) {
            logger.warn(
                    "Invalid task id submitted for completion change",
                    exception);

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to change task completion for user {}",
                    user.getUsername(),
                    exception);

            request.getSession().setAttribute(
                    "taskError",
                    "The task status could not be changed right now.");
        }

        response.sendRedirect(
                request.getContextPath() + "/tasks");
    }
}