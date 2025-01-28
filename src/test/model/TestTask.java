package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Task;

public class TestTask {
    
    Task t;

    @BeforeEach
    void runBefore() {
        t = new Task("January 31, 2025", "Do laundry", false);
    }

    @Test
    void testGetters() {
        assertEquals("January 31, 2025", t.getDate());
        assertEquals("Do laundry", t.getNote());
        assertFalse(t.getCompleted());
    }

    @Test
    void testSetters() {
        t.changeDate("January 28, 2025");
        assertEquals("January 28, 2025", t.getDate());
        t.changeNote("Do dishes");
        assertEquals("Do dishes", t.getNote());
        t.changeStatus(true);
        assertTrue(t.getCompleted());
    }
}
