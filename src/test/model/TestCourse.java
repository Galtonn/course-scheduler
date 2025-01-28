package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Course;

public class TestCourse {
    
    Course c;

    @BeforeEach
    void runBefore() {
        c = new Course("210");
    }

    @Test
    void testGetters() {
        assertEquals("210", c.getName());
    }

    @Test
    void testSetters() {
        c.changeName("110");
        assertEquals("110", c.getName());
    }
}
