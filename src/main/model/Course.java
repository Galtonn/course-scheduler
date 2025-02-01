package model;

import java.util.ArrayList;
import java.util.HashSet;

public class Course {
    String name;
    ArrayList<Task> tasks;
    HashSet<Assignment> assignments;

    public Course(String name) {
        this.name = name;
        this.tasks = new ArrayList<Task>();
        this.assignments = new HashSet<Assignment>();
    }

    // MODIFIES: tasks
    // EFFECTS: adds a task to tasks given a date and a note
    public void addTask(String date, String note) {
        this.tasks.add(new Task(date, note));
    }

    // MODIFIES: assignments
    // EFFECTS: adds an assignment to assignments given a name, a description, a due date, priority, and category
    //          If assignment added is a duplicate, the new one replaces the old one
    public void addAssignment(String name, String description, String dueDate, String priority, String category) {
        this.assignments.add(new Assignment(name, description, dueDate, priority, category));
    }

    // EFFECTS: displays all tasks created so far
    public void viewTasks() {
        int taskNum = 1;
        for (Task t : tasks) {
            System.out.println("********************************************************");
            System.out.println("Task #" + taskNum + ":");
            System.out.println("Note: " + t.getNote());
            taskNum++;
        }
    }

    // REQUIRES: i >= 0
    // MODIFIES: this
    // EFFECTS: removes a task from tasks at index i, or does nothing
    public void removeTask(int i) {
        if (hasTask(i)) {
            this.tasks.remove(i);
        }
    }

    // EFFECTS: displays all assignments created so far
    public void viewAssignments() {
        for (Assignment a : assignments) {
            System.out.println("********************************************************");
            System.out.println("Assignment name: " + a.getName());
            System.out.println("Assignment description: " + a.getNote());
            System.out.println("Due date: " + a.getDate());
            System.out.println("Assignment priority: " + a.getPriority());
            System.out.println("Assignment category: " + a.getCategory());
        }
    }

    // EFFECTS: removes an assignement from assignments given a name, or does nothing
    public void removeAssignment(String name) {
        assignments.removeIf(Assignment -> Assignment.getName().equals(name));
    }

    // EFFECT: returns true if an assignment of the given name is in assignments, otherwise false
    public Boolean hasAssignment(String name) {
        for (Assignment a : assignments) {
            if (a.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // EFFECT: returns true if a task at the given number is in tasks, otherwise false
    public Boolean hasTask(int num) {
        return num >= 0 && num < tasks.size();
    }

    // MODIFIES: this
    // EFFECTS: changes the name of the course
    public void changeName(String name) {
        this.name = name;
    }

    // EFFECTS: returns the name
    public String getName() {
        return this.name;
    }

    // EFFECTS: returns an assignment in assignments given a name, or returns null
    public Assignment getAssignment(String name) {
        for (Assignment a : assignments) {
            if (a.getName().equals(name)) {
                return a;
            }
        }
        return null;
    }

    // EFFECTS: returns a task in tasks given a number
    public Task getTask(int num) {
        return tasks.get(num);
    }

    // EFFECTS: returns tasks
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    // EFFECTS: returns assignments
    public HashSet<Assignment> getAssignments() {
        return assignments;
    }
}
