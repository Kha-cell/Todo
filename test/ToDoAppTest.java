import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;



import ToDoApp.ToDoApp;
import ToDoApp.User;


public class ToDoAppTest {

    @BeforeEach
    public void setup() {
        ToDoApp.users.clear();
        ToDoApp.loggedInUser = null;
    }

    @Test
    public void testLoginSuccess() {
        // Arrange
        ToDoApp.users.put("test", new User("test", "pass123"));

        // Act
        ToDoApp.loggedInUser = ToDoApp.users.get("test");
        boolean isValidLogin = ToDoApp.users.containsKey("test") && ToDoApp.users.get("test").password.equals("pass123");

        // Assert
        assertTrue(isValidLogin);
        assertNotNull(ToDoApp.loggedInUser);
    }

    @Test
    public void testLoginFailure() {
        // Arrange
        ToDoApp.users.put("test", new User("test", "pass123"));

        // Act
        boolean isValidLogin = ToDoApp.users.containsKey("test") && ToDoApp.users.get("test").password.equals("wrongpass");

        // Assert
        assertFalse(isValidLogin);
    }

    @Test
    public void testAddTask() {
        // Arrange
        ToDoApp.loggedInUser = new User("test", "pass123");

        // Act
        ToDoApp.loggedInUser.tasks.add("Buy milk");

        // Assert
        assertEquals(1, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Buy milk", ToDoApp.loggedInUser.tasks.get(0));
    }

    @Test
    public void testViewTasks() {
        // Arrange
        ToDoApp.loggedInUser = new User("test", "pass123");
        ToDoApp.loggedInUser.tasks.add("Task 1");
        ToDoApp.loggedInUser.tasks.add("Task 2");

        // Act & Assert
        assertEquals(2, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Task 1", ToDoApp.loggedInUser.tasks.get(0));
        assertEquals("Task 2", ToDoApp.loggedInUser.tasks.get(1));
    }

    @Test
    public void testDeleteTask() {
        // Arrange
        ToDoApp.loggedInUser = new User("test", "pass123");
        ToDoApp.loggedInUser.tasks.add("Task 1");
        ToDoApp.loggedInUser.tasks.add("Task 2");

        // Act
        ToDoApp.loggedInUser.tasks.remove(0);

        // Assert
        assertEquals(1, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Task 2", ToDoApp.loggedInUser.tasks.get(0));
    }

    @Test
    public void testLogout() {
        // Arrange
        ToDoApp.loggedInUser = new User("test", "pass123");

        // Act
        ToDoApp.loggedInUser = null;

        // Assert
        assertNull(ToDoApp.loggedInUser);
    }
}