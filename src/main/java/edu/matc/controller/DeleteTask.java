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

/**
 * Deletes a task owned by the signed in user.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/deleteTask")
public class DeleteTask extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Deletes a task belonging to the authenticated user.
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

            Task taskToDelete = user.getTaskById(id);

            if (taskToDelete != null) {
                GenericDao<Task> taskDao =
                        new GenericDao<>(Task.class);

                taskDao.delete(taskToDelete);
                user.getTasks().remove(taskToDelete);

                logger.info(
                        "Task {} deleted for user {}",
                        id,
                        user.getUsername());

            } else {
                logger.warn(
                        "User {} attempted to delete unavailable task {}",
                        user.getUsername(),
                        id);
            }

        } catch (NumberFormatException exception) {
            logger.warn(
                    "Invalid task id submitted for deletion",
                    exception);

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to delete task for user {}",
                    user.getUsername(),
                    exception);

            request.getSession().setAttribute(
                    "taskError",
                    "The task could not be deleted right now. Please try again.");
        }

        response.sendRedirect(
                request.getContextPath() + "/tasks");
    }
}