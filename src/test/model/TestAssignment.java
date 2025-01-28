package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Assignment;

public class TestAssignment {
    
    Assignment a;

    @BeforeEach
    void runBefore() {
        a = new Assignment("Phase 1", "Console based application", "January 28, 2025", false, "high", "cpsc");
    }

    @Test
    void testGetters() {
        assertEquals("Phase 1", a.getName());
        assertEquals("Console based application", a.getNote());
        assertEquals("January 28, 2025", a.getDate());
        assertFalse(a.getCompleted());
        assertEquals("high", a.getPriority());
        assertEquals("cpsc", a.getCategory());
    }

    @Test
    void testSetters() {
        a.changeName("Phase 2");
        assertEquals("Phase 2", a.getName());
        a.changeNote("GUI application");
        assertEquals("GUI application", a.getNote());
        a.changeDate("January 31, 2025");
        assertEquals("January 31, 2025", a.getDate());
        a.changeStatus(true);
        assertTrue(a.getCompleted());
        a.changePriority("low");
        assertEquals("low", a.getPriority());
        a.changeCategory("math");
        assertEquals("math", a.getCategory());
    }
}
