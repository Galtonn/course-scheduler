package model;

public class Assignment extends Task {
    String name;
    String priority; //(e.g., high, medium, low)
    String category; //(e.g., homework, project, research)
    int grade;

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

    // EFFECTS: returns the grade
    public int getGrade() {
        return this.grade;
    }
}
