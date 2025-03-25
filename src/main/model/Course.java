package model;

import java.util.ArrayList;
import java.util.HashSet;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// A course has a name and contains a list of tasks and assignments
public class Course implements Writable {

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
        EventLog.getInstance().logEvent(new Event("Added a task with the note: " + note));
    }

    // MODIFIES: this
    // EFFECTS: adds a task to tasks
    public void addTask(Task task) {
        this.tasks.add(task);
        EventLog.getInstance().logEvent(new Event("Added a task with the note: " + task.getNote()));
    }

    // MODIFIES: this
    // EFFECTS: adds an assignment to assignments given a name, a description, a due date, priority, and category
    //          If assignment added is a duplicate, the new one replaces the old one
    public void addAssignment(String name, String description, String dueDate, String priority, String category) {
        this.assignments.add(new Assignment(name, description, dueDate, priority, category));
        EventLog.getInstance().logEvent(new Event("Added an assignment with the name: " + name));
    }

    // MODIFIES: this
    // EFFECTS: adds an assignment to assignments
    public void addAssignment(Assignment assignment) {
        this.assignments.add(assignment);
        EventLog.getInstance().logEvent(new Event("Added an assignment with the name: " + assignment.getName()));
    }

    // REQUIRES: i >= 0
    // MODIFIES: this
    // EFFECTS: removes a task from tasks at index i, or does nothing
    public void removeTask(int i) {
        if (hasTask(i)) {
            EventLog.getInstance().logEvent(new Event("Removed a task with the note: " + this.tasks.get(i).getNote()));
            this.tasks.remove(i);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes an assignment from assignments given a name, or does nothing
    public boolean removeAssignment(String name) {
        boolean removed = this.assignments.removeIf(Assignment -> Assignment.getName().equals(name));
        if (removed) {
            EventLog.getInstance().logEvent(new Event("Removed an assignment with the name: " + name));
        }
        return removed;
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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", this.name);
        json.put("assignments", assignmentsToJson());
        json.put("tasks", tasksToJson());
        return json;
    }

    // EFFECTS: Converts assignments list to a JSONArray
    private JSONArray assignmentsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Assignment assignment : assignments) {
            jsonArray.put(assignment.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: Converts tasks list to a JSONArray
    private JSONArray tasksToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Task task : tasks) {
            jsonArray.put(task.toJson());
        }
        return jsonArray;
    }
}
