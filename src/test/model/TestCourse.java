package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.Course;

public class TestCourse {
    
    Course co;

    @BeforeEach
    void runBefore() {
        co = new Course("210");
    }

    @Test
    void testGetters() {
        assertEquals("210", co.getName());
    }

    @Test
    void testSetters() {
        co.changeName("110");
        assertEquals("110", co.getName());
    }
}
