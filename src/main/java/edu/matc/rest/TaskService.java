package edu.matc.rest;

import edu.matc.entity.Task;
import edu.matc.persistence.GenericDao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Provides REST services for Task Tracker tasks.
 *
 * @author JaQuan Weaver
 */
@Path("/tasks")
public class TaskService {

    private final Logger logger = LogManager.getLogger(this.getClass());

    /**
     * Returns all tasks.
     *
     * @return all tasks as JSON
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllTasks() {

        try {
            GenericDao<Task> taskDao =
                    new GenericDao<>(Task.class);

            List<Task> tasks =
                    taskDao.getAll();

            JSONArray taskArray =
                    new JSONArray();

            for (Task task : tasks) {
                taskArray.put(
                        createTaskJson(task));
            }

            return Response
                    .status(Response.Status.OK)
                    .entity(taskArray.toString())
                    .build();

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to retrieve tasks through REST service",
                    exception);

            return createErrorResponse(
                    Response.Status.INTERNAL_SERVER_ERROR,
                    "Unable to retrieve tasks");
        }
    }

    /**
     * Returns one task using its id.
     *
     * @param id task id
     * @return requested task as JSON
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTaskById(@PathParam("id") int id) {

        try {
            GenericDao<Task> taskDao =
                    new GenericDao<>(Task.class);

            Task task =
                    taskDao.getById(id);

            if (task == null) {
                return createErrorResponse(
                        Response.Status.NOT_FOUND,
                        "Task not found");
            }

            return Response
                    .status(Response.Status.OK)
                    .entity(createTaskJson(task).toString())
                    .build();

        } catch (RuntimeException exception) {
            logger.error(
                    "Unable to retrieve task {} through REST service",
                    id,
                    exception);

            return createErrorResponse(
                    Response.Status.INTERNAL_SERVER_ERROR,
                    "Unable to retrieve task");
        }
    }

    /**
     * Converts a task into JSON.
     *
     * @param task task to convert
     * @return task represented as JSON
     */
    private JSONObject createTaskJson(Task task) {

        JSONObject taskJson =
                new JSONObject();

        taskJson.put(
                "id",
                task.getId());

        taskJson.put(
                "name",
                task.getName());

        taskJson.put(
                "description",
                task.getDescription());

        taskJson.put(
                "dueDate",
                task.getDueDate());

        return taskJson;
    }

    /**
     * Creates a JSON error response.
     *
     * @param status HTTP status
     * @param message error message
     * @return REST error response
     */
    private Response createErrorResponse(
            Response.Status status,
            String message) {

        JSONObject error =
                new JSONObject();

        error.put(
                "message",
                message);

        return Response
                .status(status)
                .entity(error.toString())
                .build();
    }
}