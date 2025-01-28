package model;

import java.util.ArrayList;

public class Course {
    String name;
    ArrayList<Task> tasks;
    ArrayList<Assignment> assignments;

    public Course(String name) {
        this.name = name;
        this.tasks = new ArrayList<Task>();
        this.assignments = new ArrayList<Assignment>();
    }

    // MODIFIES: tasks
    // EFFECTS: adds a task to tasks given a name and a note
    private void addTask(String name, String note) {
        // stub
    }

    // MODIFIES: assignments
    // EFFECTS: adds an assignment to assignments given a name, a description, a due date, status, priority, and category
    private void addAssigment(String name, String description, String dueDate, Boolean completed, String priority, String category) {
        // stub
    }

    // EFFECTS: displays all tasks created so far
    private void viewTasks() {
        // stub
    }

    // EFFECTS: displays all assignments created so far
    private void viewAssignments() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: changes the name of the course
    public void changeName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }
}
