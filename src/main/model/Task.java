package model;

public class Task {
    String date;
    String note;
    Boolean completed;

    public Task(String date, String note, Boolean completed) {
        this.date = date;
        this.note = note;
        this.completed = completed;
    }

    // MODIFIES: this
    // EFFECTS: updates date of this to date
    public void updateDate(String date) {
        this.date = date;
    }

    // MODIFIES: this
    // EFFECTS: updates note of this to note
    public void updateNote(String note) {
        this.note = note;
    }

    // MODIFIES: this
    // EFFECTS: changes task completion status of this
    public void changeStatus(Boolean completed) {
        this.completed = completed;
    }

    public String getDate() {
        return date;
    }

    public String getNote() {
        return note;
    }

    public Boolean getCompleted() {
        return completed;
    }
}
