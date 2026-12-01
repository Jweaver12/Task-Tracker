package edu.matc.controller;

import edu.matc.entity.Holiday;
import edu.matc.entity.User;
import edu.matc.persistence.HolidayDao;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * Displays United States public holidays from the external holiday API.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/holidays")
public class Holidays extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        User user =
                (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/logIn");
            return;
        }

        int year = LocalDate.now().getYear();

        HolidayDao holidayDao = new HolidayDao();

        try {
            List<Holiday> holidays =
                    holidayDao.getHolidays(year);

            request.setAttribute(
                    "holidays",
                    holidays);

            request.setAttribute(
                    "year",
                    year);

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            request.setAttribute(
                    "error",
                    "Holiday information is temporarily unavailable.");

        } catch (IOException exception) {

            request.setAttribute(
                    "error",
                    "Holiday information is temporarily unavailable.");
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/holidays.jsp");

        dispatcher.forward(request, response);
    }
}