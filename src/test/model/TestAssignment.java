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
}
