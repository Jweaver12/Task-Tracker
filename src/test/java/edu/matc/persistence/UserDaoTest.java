package edu.matc.persistence;

import edu.matc.entity.Project;
import edu.matc.entity.Task;
import edu.matc.entity.User;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests User persistence and user relationship helper methods.
 *
 * @author JaQuan Weaver
 */
class UserDaoTest extends DaoTestBase {

    /**
     * Verifies a user can be retrieved by id.
     */
    @Test
    void getByIdSuccess() {
        User retrievedUser =
                userDao.getById(1);

        assertNotNull(retrievedUser);

        assertEquals(
                "jweaver",
                retrievedUser.getUsername());
    }

    /**
     * Verifies a user can be retrieved by a property value.
     */
    @Test
    void getByPropertyEqualSuccess() {
        User retrievedUser =
                userDao.getByPropertyEqual(
                        "username",
                        "jweaver");

        assertNotNull(retrievedUser);
        assertEquals(
                1,
                retrievedUser.getId());

        assertEquals(
                "jweaver",
                retrievedUser.getUsername());
    }

    /**
     * Verifies a user can find one of their projects by id.
     */
    @Test
    void getProjectByIdSuccess() {
        User user =
                userDao.getById(1);

        Project project =
                user.getProjectById(1);

        assertNotNull(project);

        assertEquals(
                "School",
                project.getName());
    }

    /**
     * Verifies a user can find one of their tasks by id.
     */
    @Test
    void getTaskByIdSuccess() {
        User user =
                userDao.getById(1);

        Task task =
                user.getTaskById(1);

        assertNotNull(task);

        assertEquals(
                "Java Assignment",
                task.getName());
    }

    /**
     * Verifies a user can be inserted.
     */
    @Test
    void insertSuccess() {
        User user =
                new User("newuser");

        int id =
                userDao.insert(user);

        assertNotEquals(
                0,
                id);

        User insertedUser =
                userDao.getById(id);

        assertNotNull(insertedUser);

        assertEquals(
                "newuser",
                insertedUser.getUsername());
    }

    /**
     * Verifies a user can be updated.
     */
    @Test
    void updateSuccess() {
        User userToUpdate =
                userDao.getById(2);

        userToUpdate.setUsername(
                "updateduser");

        userDao.update(
                userToUpdate);

        User userAfterUpdate =
                userDao.getById(2);

        assertEquals(
                "updateduser",
                userAfterUpdate.getUsername());
    }

    /**
     * Verifies deleting a user also deletes their projects and tasks.
     */
    @Test
    void deleteSuccess() {
        User userToDelete =
                userDao.getById(1);

        userDao.delete(
                userToDelete);

        assertNull(
                userDao.getById(1));

        assertNull(
                projectDao.getById(1));

        assertNull(
                taskDao.getById(1));
    }

    /**
     * Verifies all users can be returned.
     */
    @Test
    void getAllSuccess() {
        List<User> users =
                userDao.getAll();

        assertEquals(
                3,
                users.size());
    }
}