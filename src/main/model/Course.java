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
        this.tasks.add(new Task(name, note, false));
    }

    // MODIFIES: assignments
    // EFFECTS: adds an assignment to assignments given a name, a description, a due date, status, priority, and category
    private void addAssigment(String name, String description, String dueDate, Boolean completed, String priority, String category) {
        this.assignments.add(new Assignment(name, description, dueDate, completed, priority, category));
    }

    // EFFECTS: displays all tasks created so far
    private void viewTasks() {
        int taskNum = 1;
        for (Task t : tasks) {
            System.out.println("--------------------------------------------------------");
            System.out.println("Task #" + taskNum + ":");
            System.out.println("Note: " + t.getNote());
            System.out.println("Status (true for completed, false for incomplete): " + t.getCompleted());
            taskNum++;
        }
    }

    // REQUIRES: i > 0
    // MODIFIES: this
    // EFFECTS: removes a task from tasks at index i
    private void removeTask(int i) {
        this.tasks.remove(i);
    }

    // EFFECTS: displays all assignments created so far
    private void viewAssignments() {
        for (Assignment a : assignments) {
            System.out.println("--------------------------------------------------------");
            System.out.println("Assignment name: " + a.getName());
            System.out.println("Assignment description: " + a.getNote());
            System.out.println("Due date: " + a.getDate());
            System.out.println("Assignment status (true for completed, false for incomplete): " + a.getCompleted());
            System.out.println("Assignment priority: " + a.getPriority());
            System.out.println("Assignment category: " + a.getCategory());
        }
    }

    // MODIFIES: this
    // EFFECTS: changes the name of the course
    public void changeName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Task> getTasks() {
        return this.tasks;
    }

    public ArrayList<Assignment> getAssignments() {
        return this.assignments;
    }
}
