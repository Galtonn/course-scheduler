package model;

import java.util.ArrayList;
import java.util.HashSet;

// A course has a name and contains a list of tasks and assignments
public class Course {

    String name;
    ArrayList<Task> tasks;
    HashSet<Assignment> assignments;

    // EFFECTS: creates a course given the name with no tasks or assignments
    public Course(String name) {
        this.name = name;
        this.tasks = new ArrayList<Task>();
        this.assignments = new HashSet<Assignment>();
    }

    // MODIFIES: this
    // EFFECTS: adds a task to tasks given a date and a note
    public void addTask(String date, String note) {
        this.tasks.add(new Task(date, note));
    }

    // MODIFIES: this
    // EFFECTS: adds an assignment to assignments given a name, a description, a due date, priority, and category
    //          If assignment added is a duplicate, the new one replaces the old one
    public void addAssignment(String name, String description, String dueDate, String priority, String category) {
        this.assignments.add(new Assignment(name, description, dueDate, priority, category));
    }

    // REQUIRES: i >= 0
    // MODIFIES: this
    // EFFECTS: removes a task from tasks at index i, or does nothing
    public void removeTask(int i) {
        if (hasTask(i)) {
            this.tasks.remove(i);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes an assignment from assignments given a name, or does nothing
    public void removeAssignment(String name) {
        this.assignments.removeIf(Assignment -> Assignment.getName().equals(name));
    }

    // EFFECT: returns true if an assignment of the given name is in assignments, otherwise false
    public Boolean hasAssignment(String name) {
        for (Assignment a : this.assignments) {
            if (a.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // EFFECT: returns true if a task at the given index is in tasks, otherwise false
    public Boolean hasTask(int num) {
        return num >= 0 && num < this.tasks.size();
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
        for (Assignment a : this.assignments) {
            if (a.getName().equals(name)) {
                return a;
            }
        }
        return null;
    }

    // EFFECTS: returns a task in tasks given a number
    public Task getTask(int num) {
        return this.tasks.get(num);
    }

    // EFFECTS: returns tasks
    public ArrayList<Task> getTasks() {
        return this.tasks;
    }

    // EFFECTS: returns assignments
    public HashSet<Assignment> getAssignments() {
        return this.assignments;
    }
}
