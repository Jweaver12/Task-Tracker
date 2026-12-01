package edu.matc.controller;

import edu.matc.entity.Project;
import edu.matc.entity.User;
import edu.matc.persistence.GenericDao;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Displays and creates projects for the signed in user.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/projects")
public class Projects extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        showProjects(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        User user = getCurrentUser(request, response);
        if (user == null) {
            return;
        }

        String name = request.getParameter("name");

        if (name == null || name.isBlank()) {
            request.setAttribute("error", "Project name is required.");
            showProjects(request, response);
            return;
        }

        Project project = new Project(name.trim());
        project.setUser(user);

        GenericDao<Project> projectDao = new GenericDao<>(Project.class);
        int id = projectDao.insert(project);
        project.setId(id);

        user.getProjects().add(project);

        response.sendRedirect(request.getContextPath() + "/projects");
    }

    private void showProjects(HttpServletRequest request,
                              HttpServletResponse response)
            throws ServletException, IOException {

        User user = getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/projects.jsp");

        dispatcher.forward(request, response);
    }

    private User getCurrentUser(HttpServletRequest request,
                                HttpServletResponse response)
            throws IOException {

        User user = (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/logIn");
        }

        return user;
    }
}