package edu.matc.controller;

import edu.matc.entity.Task;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Displays tasks for the signed in user.
 *
 * @author JaQuan Weaver
 */
@WebServlet("/tasks")
public class ViewTasks extends HttpServlet {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Displays the user's active and completed tasks.
     * Holiday data is also checked so tasks due on a public
     * holiday can display a warning.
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

        boolean hasActiveTasks = false;
        boolean hasCompletedTasks = false;

        for (Task task : user.getTasks()) {
            if (task.isCompleted()) {
                hasCompletedTasks = true;
            } else {
                hasActiveTasks = true;
            }
        }

        request.setAttribute(
                "hasActiveTasks",
                hasActiveTasks);

        request.setAttribute(
                "hasCompletedTasks",
                hasCompletedTasks);

        loadHolidayWarnings(
                user,
                request);

        Object taskError =
                request.getSession().getAttribute("taskError");

        if (taskError != null) {
            request.setAttribute(
                    "taskError",
                    taskError);

            request.getSession()
                    .removeAttribute("taskError");
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/tasks.jsp");

        dispatcher.forward(request, response);
    }

    /**
     * Checks task due dates against Nager.Date holiday data.
     * Task display continues normally if the external API
     * is temporarily unavailable.
     *
     * @param user authenticated user
     * @param request servlet request
     */
    private void loadHolidayWarnings(User user,
                                     HttpServletRequest request) {

        Map<Integer, String> holidayWarnings =
                new HashMap<>();

        Set<Integer> years =
                new HashSet<>();

        for (Task task : user.getTasks()) {
            if (task.getDueDate() != null) {
                years.add(
                        task.getDueDate().getYear());
            }
        }

        if (years.isEmpty()) {
            request.setAttribute(
                    "holidayWarnings",
                    holidayWarnings);

            return;
        }

        try {
            HolidayDao holidayDao =
                    new HolidayDao();

            Map<LocalDate, String> holidayNamesByDate =
                    new HashMap<>();

            for (Integer year : years) {
                holidayNamesByDate.putAll(
                        holidayDao.getHolidayNamesByDate(year));
            }

            for (Task task : user.getTasks()) {
                String holidayName =
                        holidayNamesByDate.get(
                                task.getDueDate());

                if (holidayName != null) {
                    holidayWarnings.put(
                            task.getId(),
                            holidayName);
                }
            }

        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();

            logger.error(
                    "Holiday check was interrupted while displaying tasks",
                    exception);

            request.setAttribute(
                    "holidayWarningError",
                    true);

        } catch (IOException exception) {
            logger.warn(
                    "Holiday warnings are unavailable while displaying tasks",
                    exception);

            request.setAttribute(
                    "holidayWarningError",
                    true);

        } catch (Exception exception) {
            logger.error(
                    "Unexpected error while checking task holiday dates",
                    exception);

            request.setAttribute(
                    "holidayWarningError",
                    true);
        }

        request.setAttribute(
                "holidayWarnings",
                holidayWarnings);
    }
}