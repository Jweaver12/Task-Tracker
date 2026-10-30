package edu.matc.rest;

import edu.matc.entity.Task;
import edu.matc.persistence.GenericDao;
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

    /**
     * Returns all tasks.
     *
     * @return all tasks as JSON
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllTasks() {

        GenericDao<Task> taskDao = new GenericDao<>(Task.class);
        List<Task> tasks = taskDao.getAll();

        JSONArray taskArray = new JSONArray();

        for (Task task : tasks) {
            JSONObject taskJson = createTaskJson(task);
            taskArray.put(taskJson);
        }

        return Response.status(Response.Status.OK)
                .entity(taskArray.toString())
                .build();
    }

    /**
     * Returns one task using its id.
     *
     * @param id task id
     * @return the requested task as JSON
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTaskById(@PathParam("id") int id) {

        GenericDao<Task> taskDao = new GenericDao<>(Task.class);
        Task task = taskDao.getById(id);

        if (task == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"message\":\"Task not found\"}")
                    .build();
        }

        JSONObject taskJson = createTaskJson(task);

        return Response.status(Response.Status.OK)
                .entity(taskJson.toString())
                .build();
    }

    /**
     * Converts a task into JSON.
     *
     * @param task task to convert
     * @return task represented as JSON
     */
    private JSONObject createTaskJson(Task task) {

        JSONObject taskJson = new JSONObject();

        taskJson.put("id", task.getId());
        taskJson.put("name", task.getName());
        taskJson.put("description", task.getDescription());
        taskJson.put("dueDate", task.getDueDate());

        return taskJson;
    }
}