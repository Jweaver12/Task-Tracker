package edu.matc.controller;

import edu.matc.entity.Task;
import edu.matc.entity.User;
import edu.matc.persistence.GenericDao;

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
            int id =
                    Integer.parseInt(request.getParameter("id"));

            Task taskToDelete = null;

            for (Task task : user.getTasks()) {
                if (task.getId() == id) {
                    taskToDelete = task;
                    break;
                }
            }

            if (taskToDelete != null) {
                GenericDao<Task> taskDao =
                        new GenericDao<>(Task.class);

                taskDao.delete(taskToDelete);
                user.getTasks().remove(taskToDelete);
            }

        } catch (NumberFormatException exception) {
            // Invalid task ids return the user to the task list.
        }

        response.sendRedirect(
                request.getContextPath() + "/tasks");
    }
}