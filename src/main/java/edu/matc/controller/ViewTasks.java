package edu.matc.controller;

import edu.matc.entity.Task;
import edu.matc.persistence.GenericDao;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Displays tasks from the database.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/tasks")
public class ViewTasks extends HttpServlet {

    /**
     * Retrieves all tasks and sends them to the tasks JSP.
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

        GenericDao<Task> taskDao =
                new GenericDao<>(Task.class);

        List<Task> tasks = taskDao.getAll();

        request.setAttribute("tasks", tasks);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/tasks.jsp");

        dispatcher.forward(request, response);
    }
}