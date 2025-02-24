package persistence;

import model.Assignment;
import model.Course;
import model.Task;
import ui.Menu;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import java.util.ArrayList;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JsonWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    @Test
    void testWriterInvalidFile() {
        try {
            Menu mn = new Menu();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyMenu() {
        try {
            Menu mn = new Menu();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyMenu.json");
            writer.open();
            writer.write(mn);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyMenu.json");
            mn = reader.read();
            assertEquals(0, mn.numCourses());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralMenu() {
        try {
            Menu mn = new Menu();
            ArrayList<Course> courses = new ArrayList<Course>(mn.getCourses());
            courses.add(new Course("Physics 101"));
            courses.add(new Course("Calculus I"));
            courses.get(0).addAssignment("Homework 1", "Solve problems on Newton's Laws", "2025-03-10", "High", "Homework");
            courses.get(0).addAssignment("Lab Report 2", "Write a report on projectile motion", "2025-03-15", "Medium", "Lab Report");
            courses.get(1).addAssignment("Quiz 1", "Limits and Continuity", "2025-03-08", "High", "Quiz");
            courses.get(0).addTask("2025-02-25", "Review lecture notes on kinematics");
            courses.get(0).addTask("2025-03-05", "Start working on Homework 1");
            courses.get(1).addTask("2025-03-01", "Practice differentiation problems");
            HashSet<Course> hs1 = new HashSet<Course>(courses);
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralMenu.json");
            mn.setCourses(hs1);
            writer.open();
            writer.write(mn);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralMenu.json");
            mn = reader.read();
            ArrayList<Course> courses2 = new ArrayList<>(mn.getCourses());
            assertEquals(2, courses2.size());
            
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
            fail("Exception should not have been thrown");
        }
    }
}