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
}
