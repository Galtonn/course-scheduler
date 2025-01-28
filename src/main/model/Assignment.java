package model;

public class Assignment extends Task {
    String name;
    String priority; //(e.g., high, medium, low)
    String category; //(e.g., homework, project, research)
    int grade;

    public Assignment(String name, String description, String dueDate, Boolean completed, String priority, String category) {
        super(dueDate, description, completed);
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
    // EFFECTS: updates grade of this to grade
    public void updateGrade(int grade) {
        this.grade = grade;
    }

    public String getName() {
        return this.name;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getCategory() {
        return this.category;
    }

    public int getGrade() {
        return this.grade;
    }
}
