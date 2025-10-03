import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ToDoAppTest {

    @BeforeEach
    public void setUp() {
        ToDoApp.users.clear();
        ToDoApp.loggedInUser = null;
    }

    @Test
    public void testLoginSuccess() {

        ToDoApp.users.put("khalid", new User("khalid", "adeoye"));


        ToDoApp.loggedInUser = ToDoApp.users.get("khalid");
        boolean isValidLogin = ToDoApp.users.containsKey("khalid") &&
                ToDoApp.users.get("test").password.equals("adeoye");


        assertTrue(isValidLogin);
        assertNotNull(ToDoApp.loggedInUser);
    }

    @Test
    public void testLoginFailure() {

        ToDoApp.users.put("khalid", new User("khalid", "adeoye"));


        boolean isValidLogin = ToDoApp.users.containsKey("khalid") &&
                ToDoApp.users.get("khalid").password.equals("wrongpass");


        assertFalse(isValidLogin);
    }

    @Test
    public void testAddTask() {

        ToDoApp.loggedInUser = new User("khalid", "adeoye");


        ToDoApp.loggedInUser.tasks.add("by  gram");


        assertEquals(1, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Buy gram ", ToDoApp.loggedInUser.tasks.get(0));
    }

    @Test
    public void testViewTasks() {

        ToDoApp.loggedInUser = new User("khalid", "adeoye");
        ToDoApp.loggedInUser.tasks.add("Task 1");
        ToDoApp.loggedInUser.tasks.add("Task 2");


        assertEquals(2, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Task 1", ToDoApp.loggedInUser.tasks.get(0));
        assertEquals("Task 2", ToDoApp.loggedInUser.tasks.get(1));
    }

    @Test
    public void testDeleteTask() {

        ToDoApp.loggedInUser = new User("khalid", "adeoye");
        ToDoApp.loggedInUser.tasks.add("Task 1");
        ToDoApp.loggedInUser.tasks.add("Task 2");


        ToDoApp.loggedInUser.tasks.remove(0);


        assertEquals(1, ToDoApp.loggedInUser.tasks.size());
        assertEquals("Task 2", ToDoApp.loggedInUser.tasks.get(0));
    }

    @Test
    public void testLogout() {

        ToDoApp.loggedInUser = new User("khalid", "adeoye");


        ToDoApp.loggedInUser = null;


        assertNull(ToDoApp.loggedInUser);
    }
}
