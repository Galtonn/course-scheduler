package model;

import java.util.Objects;

import org.json.JSONObject;

// An assignment is a type of task that has more properties
public class Assignment extends Task {
    String name;
    String priority; //(e.g., high, medium, low)
    String category; //(e.g., homework, project, research)
    int grade;

    // EFFECTS: creates an assignment given a name, description, due date,
    //          priority, and category and with no initial grade
    public Assignment(String name, String description, String dueDate, String priority, String category) {
        super(dueDate, description);
        this.name = name;
        this.priority = priority;
        this.category = category;
        this.grade = 0;
    }

    // MODIFIES: this
    // EFFECTS: changes name of this to name
    public void changeName(String name) {
        this.name = name;
    }

    // MODIFIES: this
    // EFFECTS: changes priority of this to priority
    public void changePriority(String priority) {
        this.priority = priority;
    }

    // MODIFIES: this
    // EFFECTS: changes category of this to category
    public void changeCategory(String category) {
        this.category = category;
    }

    // MODIFIES: this
    // EFFECTS: changes grade of this to grade
    public void changeGrade(int grade) {
        this.grade = grade;
    }

    // EFFECTS: returns the name
    public String getName() {
        return this.name;
    }

    // EFFECTS: returns the priority
    public String getPriority() {
        return this.priority;
    }

    // EFFECTS: returns the category
    public String getCategory() {
        return this.category;
    }

    // EFFECTS: returns "N/A" if the grade is 0, otherwise returns string representation of the grade
    public String getGrade() {
        if (grade == 0) {
            return "N/A";
        }
        return Integer.toString(this.grade);
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", this.name);
        json.put("note", this.note);
        json.put("date", this.date);
        json.put("priority", this.priority);
        json.put("category", this.category);
        json.put("grade", this.grade);
        return json;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Assignment assignment = (Assignment) obj;
        return Objects.equals(this.name, assignment.name)
               && Objects.equals(this.note, assignment.note)
               && Objects.equals(this.date, assignment.date)
               && Objects.equals(this.priority, assignment.priority)
               && Objects.equals(this.category, assignment.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.note, this.date, this.priority, this.category);
    }
}
