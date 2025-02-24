package persistence;

import model.Assignment;
import model.Course;
import model.Task;
import ui.Menu;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Menu mn = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyMenu() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyMenu.json");
        try {
            Menu mn = reader.read();
            assertEquals(0, mn.numCourses());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralMenu() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralMenu.json");
        try {
            Menu mn = reader.read();
            ArrayList<Course> courses = new ArrayList<>(mn.getCourses());
            assertEquals(2, courses.size());
            
            ArrayList<Task> tasks1 = new ArrayList<>();
            tasks1.add(new Task("2025-02-25", "Review lecture notes on kinematics"));
            tasks1.add(new Task("2025-03-05", "Start working on Homework 1"));
            HashSet<Assignment> assignments1 = new HashSet<>();
            assignments1.add(new Assignment("Homework 1", "Solve problems on Newton's Laws", "2025-03-10", "High", "Homework"));
            assignments1.add(new Assignment("Lab Report 2", "Write a report on projectile motion", "2025-03-15", "Medium", "Lab Report"));
            System.out.println(tasks1);
            checkCourse("Physics 101", tasks1, assignments1, courses.get(0));
            
            ArrayList<Task> tasks2 = new ArrayList<>();
            tasks2.add(new Task("2025-03-01", "Practice differentiation problems"));
            HashSet<Assignment> assignments2 = new HashSet<>();
            assignments2.add(new Assignment("Quiz 1", "Limits and Continuity", "2025-03-08", "High", "Quiz"));
            checkCourse("Calculus I", tasks2, assignments2, courses.get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}