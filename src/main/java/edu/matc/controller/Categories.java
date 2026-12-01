package edu.matc.controller;

import edu.matc.entity.Category;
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
 * Displays and creates categories used to organize tasks.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/categories")
public class Categories extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showCategories(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!isSignedIn(request, response)) {
            return;
        }

        String name = request.getParameter("name");

        if (name == null || name.isBlank()) {
            request.setAttribute("error", "Category name is required.");
            showCategories(request, response);
            return;
        }

        String trimmedName = name.trim();

        GenericDao<Category> categoryDao =
                new GenericDao<>(Category.class);

        for (Category category : categoryDao.getAll()) {
            if (category.getName().equalsIgnoreCase(trimmedName)) {
                request.setAttribute(
                        "error",
                        "That category already exists.");

                showCategories(request, response);
                return;
            }
        }

        categoryDao.insert(new Category(trimmedName));

        response.sendRedirect(
                request.getContextPath() + "/categories");
    }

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

        dispatcher.forward(request, response);
    }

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