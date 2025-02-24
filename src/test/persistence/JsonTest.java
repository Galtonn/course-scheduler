package persistence;

import model.Assignment;
import model.Course;
import model.Task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;

public class JsonTest {
    protected void checkCourse(String name, ArrayList<Task> tasks, HashSet<Assignment> assignments, Course course) {
        assertEquals(name, course.getName());
        assertTrue(new HashSet<>(tasks).equals(new HashSet<>(course.getTasks())));
        assertTrue(new HashSet<>(assignments).equals(new HashSet<>(course.getAssignments())));
    }
}
