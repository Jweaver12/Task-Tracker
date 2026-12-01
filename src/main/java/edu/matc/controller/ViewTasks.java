package edu.matc.controller;

import edu.matc.entity.Task;
import edu.matc.entity.User;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Displays tasks for the signed in user.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/tasks")
public class ViewTasks extends HttpServlet {

    /**
     * Sends the signed in user to the task dashboard.
     * The user's tasks are available through the User object stored
     * in the HTTP session during authentication.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if the request cannot be processed
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/logIn");
            return;
        }

        boolean hasActiveTasks = false;
        boolean hasCompletedTasks = false;

        for (Task task : user.getTasks()) {
            if (task.isCompleted()) {
                hasCompletedTasks = true;
            } else {
                hasActiveTasks = true;
            }
        }

        request.setAttribute("hasActiveTasks", hasActiveTasks);
        request.setAttribute("hasCompletedTasks", hasCompletedTasks);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/tasks.jsp");

        dispatcher.forward(request, response);
    }
}