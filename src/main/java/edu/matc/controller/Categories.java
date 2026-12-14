package edu.matc.controller;

import edu.matc.entity.Category;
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
 * Displays and creates categories used to organize tasks.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/categories")
public class Categories extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays available task categories.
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

        showCategories(request, response);
    }

    /**
     * Creates a category after validating its name.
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

        if (!isSignedIn(request, response)) {
            return;
        }

        String name =
                request.getParameter("name");

        if (name == null || name.isBlank()) {
            request.setAttribute(
                    "error",
                    "Category name is required.");

            showCategories(request, response);

            return;
        }

        String trimmedName =
                name.trim();

        try {
            GenericDao<Category> categoryDao =
                    new GenericDao<>(Category.class);

            for (Category category : categoryDao.getAll()) {
                if (category.getName()
                        .equalsIgnoreCase(trimmedName)) {

                    request.setAttribute(
                            "error",
                            "That category already exists.");

                    showCategories(request, response);

                    return;
                }
            }

            int id =
                    categoryDao.insert(
                            new Category(trimmedName));

            logger.info(
                    "Category {} created with id {}",
                    trimmedName,
                    id);

            response.sendRedirect(
                    request.getContextPath() + "/categories");

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to create category {}",
                    trimmedName,
                    exception);

            request.setAttribute(
                    "error",
                    "The category could not be created right now.");

            showCategories(request, response);
        }
    }

    /**
     * Loads categories and displays the category page.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if forwarding fails
     * @throws IOException if an input or output error occurs
     */
    private void showCategories(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException {

        if (!isSignedIn(request, response)) {
            return;
        }

        GenericDao<Category> categoryDao =
                new GenericDao<>(Category.class);

        request.setAttribute(
                "categories",
                categoryDao.getAll());

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/categories.jsp");

        dispatcher.forward(
                request,
                response);
    }

    /**
     * Checks whether a user is authenticated.
     *
     * @param request servlet request
     * @param response servlet response
     * @return true when the user is signed in
     * @throws IOException if redirecting fails
     */
    private boolean isSignedIn(HttpServletRequest request,
                               HttpServletResponse response)
            throws IOException {

        User user =
                (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/logIn");

            return false;
        }

        return true;
    }
}