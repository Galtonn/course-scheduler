package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class TestCourse {
    
    Course co;

    @BeforeEach
    void runBefore() {
        co = new Course("210");
        co.addTask("2024", "note1");
        co.addTask("2025", "note2");
        co.addAssignment("a", "b", "c", "d", "e");
        co.addAssignment("a1", "b1", "c1", "d1", "e1");
    }

    @Test
    void testAddTask() {
        assertEquals(2, co.getTasks().size());
    }

    @Test
    void testAddAssignments() {
        assertEquals(2, co.getAssignments().size());
    }

    @Test
    void testRemoveTask() {
        co.removeTask(10);
        assertEquals(2, co.getTasks().size());
        co.removeTask(0);
        assertEquals(1, co.getTasks().size());
        co.removeTask(0);
        assertEquals(0, co.getTasks().size());
    }

    @Test
    void testRemoveAssignment() {
        co.removeAssignment("a2");
        assertEquals(2, co.getAssignments().size());
        co.removeAssignment("a");
        assertEquals(1, co.getAssignments().size());
        co.removeAssignment("a1");
        assertEquals(0, co.getAssignments().size());
        co.removeAssignment("a2");
        assertEquals(0, co.getAssignments().size());
    }

    @Test
    void testHasAssignment() {
        assertTrue(co.hasAssignment("a"));
        assertTrue(co.hasAssignment("a1"));
        assertFalse(co.hasAssignment("3"));
    }

    @Test
    void testHasTask() {
        assertTrue(co.hasTask(0));
        assertTrue(co.hasTask(1));
        assertFalse(co.hasTask(2));
        assertFalse(co.hasTask(100));
        assertFalse(co.hasTask(-1));
    }

    @Test
    void testGetters() {
        ArrayList<Assignment> list = new ArrayList<>(co.getAssignments());
        assertEquals("210", co.getName());
        assertEquals(list.get(0), co.getAssignment("a"));
        assertEquals(list.get(1), co.getAssignment("a1"));
        assertNull(co.getAssignment("a2"));
        assertEquals(co.getTasks().get(0), co.getTask(0));
    }

    @Test
    void testSetters() {
        co.changeName("110");
        assertEquals("110", co.getName());
    }
}
