package ui;

import java.util.ArrayList;
import java.util.Scanner;

import model.Course;

public class Menu {
    static ArrayList<Course> courses;
    Scanner s;

    public Menu() {
        courses = new ArrayList<Course>();
        s = new Scanner(System.in);
        coursePrompt();
    }

    // EFFECTS: asks the user if they want to exit the program, add a course, delete a course, or edit existing course
    private void coursePrompt() {
        while (true) {
            String n;
            System.out.println("-----------------------------------------------------");
            System.out.println("Welcome to your personal scheduler!");
            System.out.println("-----------------------------------------------------");
            System.out.println("Here are your options:");
            System.out.println("A) Add a new course");
            System.out.println("B) Delete a course");
            System.out.println("C) Edit existing course");
            System.out.println("D) View courses so far");
            System.out.println("E) Exit the program");
            System.out.println("-----------------------------------------------------");
            System.out.println("Please enter a letter corresponding to an option");
            System.out.println("-----------------------------------------------------");
            String ans = s.next();

            if (ans.equals("A")) {
                System.out.println("-----------------------------------------------------");
                System.out.println("What is the name of the course to add?");
                System.out.println("-----------------------------------------------------");
                n = s.next();
                addCourse(n);
                System.out.println("-----------------------------------------------------");
                System.out.println("Added!");
            } else if (ans.equals("B")) {
                System.out.println("-----------------------------------------------------");
                System.out.println("What is the name of the course to delete?");
                System.out.println("-----------------------------------------------------");
                n = s.next();
                deleteCourse(n);
                System.out.println("-----------------------------------------------------");
                System.out.println("Deleted (if the name wasn't found, nothing was done)!");
            } else if (ans.equals("C")) {
                System.out.println("-----------------------------------------------------");
                System.out.println("What is the name of the course?");
                System.out.println("-----------------------------------------------------");
                n = s.next();
                while (true) {
                    if (coursesContains(n)) {
                        System.out.println("-----------------------------------------------------");
                        System.out.println("Here are your options:");
                        System.out.println("A) Add a new assignment");
                        System.out.println("B) Add a new task");
                        System.out.println("C) Delete an existing assignment");
                        System.out.println("D) Delete an existing task");
                        System.out.println("E) Edit an existing assignment");
                        System.out.println("F) Edit an existing task");
                        System.out.println("G) View assignments");
                        System.out.println("H) View tasks");
                        System.out.println("I) Return to courses");
                        System.out.println("-----------------------------------------------------");
                        System.out.println("Please enter a letter corresponding to an option");
                        System.out.println("-----------------------------------------------------");
                        String ans2 = s.next();

                        if (ans2.equals("A")) {

                        } else if (ans2.equals("B")) {

                        } else if (ans2.equals("C")) {
                            
                        } else if (ans2.equals("D")) {
                            
                        } else if (ans2.equals("E")) {
                            // PAIN
                        } else if (ans2.equals("F")) {
                            // PAIN
                        } else if (ans2.equals("G")) {
                            
                        } else if (ans2.equals("H")) {
                            
                        } else if (ans2.equals("I")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Returning to courses...");
                            break;
                        } else {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Invalid option. Please try again!");
                        }
                    } else {
                        System.out.println("-----------------------------------------------------");
                        System.out.println("Course not found! Please try again!");
                        break;
                    }
                }
            } else if (ans.equals("D")) {
                System.out.println("-----------------------------------------------------");
                for (Course c : courses) {
                    System.out.println(c.getName());
                }
            } else if (ans.equals("E")) {
                System.out.println("-----------------------------------------------------");
                System.out.println("Have a nice day!");
                break;
            } else {
                System.out.println("-----------------------------------------------------");
                System.out.println("Invalid option. Please try again!");
            }
        }
    }

    // REQUIRES: name is not a duplicate of names in courses already
    // MODIFIES: courses
    // EFFECTS: adds a new course to courses with the given name
    private void addCourse(String name) {
        courses.add(new Course(name));
    }

    // MODIFIES: courses
    // EFFECTS: deletes a course in courses with the given name or does nothing if its not in the list
    private void deleteCourse(String name) {
        for (Course c : courses) {
            if (c.getName().equals(name)) {
                courses.remove(c);
            }
        }
    }

    // EFFECTS: returns true if a course with name could be found in courses, otherwise false
    private Boolean coursesContains(String name) {
        for (Course c : courses) {
            if (c.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
}