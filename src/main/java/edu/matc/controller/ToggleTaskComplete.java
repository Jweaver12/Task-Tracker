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
import java.util.HashSet;

/**
 * Changes a task between active and completed.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/toggleTask")
public class ToggleTaskComplete extends HttpServlet {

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

            for (Task task : user.getTasks()) {
                if (task.getId() == id) {

                    task.setCompleted(
                            !task.isCompleted());

                    GenericDao<Task> taskDao =
                            new GenericDao<>(Task.class);

                    taskDao.update(task);

                    user.setTasks(
                            new HashSet<>(user.getTasks()));

                    break;
                }
            }

        } catch (NumberFormatException exception) {
            // Invalid task ids return the user to the task list.
        }

        response.sendRedirect(
                request.getContextPath() + "/tasks");
    }
}