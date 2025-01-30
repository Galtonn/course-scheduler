package ui;

import java.util.ArrayList;
import java.util.Scanner;

import model.Assignment;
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
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the name of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the description of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String d = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the due date of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String dd = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the priority of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String p = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the category of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String ca = s.next();
                            getCourse(n).addAssignment(na, d, dd, p, ca);
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Added assignment!");
                        } else if (ans2.equals("B")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the the note for the task:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the date of the task:");
                            System.out.println("-----------------------------------------------------");
                            String dd = s.next();
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Added task!");
                            getCourse(n).addTask(dd, na);
                        } else if (ans2.equals("C")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the name of the assignment to delete:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();
                            getCourse(n).removeAssignment(na);
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Removed assignment (if assignment was not found, nothing was done)!");
                        } else if (ans2.equals("D")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the number of the task to delete:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();
                            int num = Integer.valueOf(na);
                            num--;
                            getCourse(n).removeTask(num);
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Removed task (if task was not found, nothing was done)!");
                        } else if (ans2.equals("E")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the name of the assignment:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();

                            while (true) {
                                if (getCourse(n).hasAssignment(na)) {
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Here are your options:");
                                    System.out.println("A) Change assignment name");
                                    System.out.println("B) Change assignment description");
                                    System.out.println("C) Change assignment due date");
                                    System.out.println("D) Change assignment priority");
                                    System.out.println("E) Change assignment category");
                                    System.out.println("F) Update assignment grade");
                                    System.out.println("G) Return to course");
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Please enter a letter corresponding to an option");
                                    System.out.println("-----------------------------------------------------");
                                    String op = s.next();

                                    if (op.equals("A")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new name of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getAssignment(na).changeName(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("B")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new description of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getAssignment(na).changeNote(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("C")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new due date of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getAssignment(na).changeDate(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("D")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new priority of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getAssignment(na).changePriority(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("E")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new category of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getAssignment(na).changeCategory(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("F")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new grade of the assignment?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        int g = Integer.valueOf(nam);
                                        getCourse(n).getAssignment(na).changeGrade(g);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("G")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Returning to course...");
                                        break;
                                    } else {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Invalid option. Please try again!");
                                    }
                                } else {
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Name not found. Please try again!");
                                    break;
                                }
                            }
                        } else if (ans2.equals("F")) {
                            System.out.println("-----------------------------------------------------");
                            System.out.println("Please enter the number of the task:");
                            System.out.println("-----------------------------------------------------");
                            String na = s.next();
                            int num = Integer.valueOf(na);
                            num--;

                            while (true) {
                                if (getCourse(n).hasTask(num)) {
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Here are your options:");
                                    System.out.println("A) Change task date");
                                    System.out.println("B) Change task note");
                                    System.out.println("C) Return to course");
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Please enter a letter corresponding to an option");
                                    System.out.println("-----------------------------------------------------");
                                    String op = s.next();

                                    if (op.equals("A")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new date of the task?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getTask(num).changeDate(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("B")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("What is the new note of the task?");
                                        System.out.println("-----------------------------------------------------");
                                        String nam = s.next();
                                        getCourse(n).getTask(num).changeNote(nam);
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Done!");
                                    } else if (op.equals("C")) {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Returning to course...");
                                        break;
                                    } else {
                                        System.out.println("-----------------------------------------------------");
                                        System.out.println("Invalid option. Please try again!");
                                    }
                                } else {
                                    System.out.println("-----------------------------------------------------");
                                    System.out.println("Name not found. Please try again!");
                                    break;
                                }
                            }
                        } else if (ans2.equals("G")) {
                            getCourse(n).viewAssignments();
                        } else if (ans2.equals("H")) {
                            getCourse(n).viewTasks();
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
        courses.removeIf(Course -> Course.getName().equals(name));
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

    // EFFECTS: finds and returns the course that corresponds to the given name, or returns null
    private Course getCourse(String name) {
        for (Course c : courses) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
    }
}