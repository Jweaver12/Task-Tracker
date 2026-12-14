package edu.matc.controller;

import edu.matc.entity.Holiday;
import edu.matc.entity.User;
import edu.matc.persistence.HolidayDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

/**
 * Displays United States public holidays from Nager.Date.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/holidays")
public class Holidays extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Retrieves and displays public holidays for the current year.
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

        User user =
                (User) request.getSession().getAttribute("user");

        if (user == null) {
            response.sendRedirect(
                    request.getContextPath() + "/logIn");

            return;
        }

        int year = LocalDate.now().getYear();

        request.setAttribute("year", year);

        try {
            HolidayDao holidayDao = new HolidayDao();

            List<Holiday> holidays =
                    holidayDao.getHolidays(year);

            request.setAttribute(
                    "holidays",
                    holidays);

        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();

            logger.error(
                    "Holiday API request was interrupted",
                    exception);

            setHolidayError(request);

        } catch (IOException exception) {
            logger.error(
                    "Unable to retrieve holiday information",
                    exception);

            setHolidayError(request);

        } catch (Exception exception) {
            logger.error(
                    "Unexpected error retrieving holiday information",
                    exception);

            setHolidayError(request);
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/holidays.jsp");

        dispatcher.forward(request, response);
    }

    /**
     * Sets a user friendly holiday API error.
     *
     * @param request servlet request
     */
    private void setHolidayError(HttpServletRequest request) {
        request.setAttribute(
                "holidays",
                Collections.emptyList());

        request.setAttribute(
                "error",
                "Holiday information is temporarily unavailable.");
    }
}