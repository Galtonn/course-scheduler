package ui;

import java.util.ArrayList;

import model.Course;

public class Menu {
    ArrayList<Course> courses;

    public Menu() {
        courses = new ArrayList<Course>();
        coursePrompt();
    }

    // EFFECTS: asks the user if they want to exit the program, add a course, or enter a course
    private void coursePrompt() {
        // stub
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses with the given name
    private void addCourse(String name) {
        // stub
    }
}