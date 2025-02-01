package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Task;

public class TestTask {
    
    Task ta;

    @BeforeEach
    void runBefore() {
        ta = new Task("January 31, 2025", "Do laundry");
    }

    @Test
    void testGetters() {
        assertEquals("January 31, 2025", ta.getDate());
        assertEquals("Do laundry", ta.getNote());
    }

    @Test
    void testSetters() {
        ta.changeDate("January 28, 2025");
        assertEquals("January 28, 2025", ta.getDate());
        ta.changeNote("Do dishes");
        assertEquals("Do dishes", ta.getNote());
        ta.changeStatus(true);
    }
}
