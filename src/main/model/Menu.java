package model;

import java.util.ArrayList;

public class Menu {
    ArrayList<Course> courses;

    public Menu() {
        courses = new ArrayList<>();
        coursePrompt();
    }

    // EFFECTS: asks the user if they want to exit the program or add a course
    private void coursePrompt() {
        // stub
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses with the given name
    private void addCourse(String name) {
        // stub
    }
    //test
}