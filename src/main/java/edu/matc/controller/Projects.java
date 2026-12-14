package edu.matc.controller;

import edu.matc.entity.Project;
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

/**
 * Displays and creates projects for the signed in user.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/projects")
public class Projects extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays projects belonging to the authenticated user.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showProjects(request, response);
    }

    /**
     * Creates a project belonging to the authenticated user.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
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

        if (name == null || name.isBlank()) {
            request.setAttribute(
                    "error",
                    "Project name is required.");

            showProjects(request, response);

            return;
        }

        String trimmedName =
                name.trim();

        try {
            Project project =
                    new Project(trimmedName);

            project.setUser(user);

            GenericDao<Project> projectDao =
                    new GenericDao<>(Project.class);

            int id =
                    projectDao.insert(project);

            project.setId(id);

            user.getProjects().add(project);

            logger.info(
                    "Project {} created for user {}",
                    id,
                    user.getUsername());

            response.sendRedirect(
                    request.getContextPath() + "/projects");

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to create project for user {}",
                    user.getUsername(),
                    exception);

            request.setAttribute(
                    "error",
                    "The project could not be created right now.");

            showProjects(request, response);
        }
    }

    /**
     * Displays the project page.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
    private void showProjects(HttpServletRequest request,
                              HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                getCurrentUser(request, response);

        if (user == null) {
            return;
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/projects.jsp");

        dispatcher.forward(
                request,
                response);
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
}