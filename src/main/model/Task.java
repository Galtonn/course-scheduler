package model;

// A task represents work that needs to be completed
public class Task {

    String date;
    String note;
    Boolean completed;

    // EFFECTS: creates a task given a date and a note
    public Task(String date, String note) {
        this.date = date;
        this.note = note;
    }

    // MODIFIES: this
    // EFFECTS: changes date of this to date
    public void changeDate(String date) {
        this.date = date;
    }

    // MODIFIES: this
    // EFFECTS: changes note of this to note
    public void changeNote(String note) {
        this.note = note;
    }

    // MODIFIES: this
    // EFFECTS: changes task completion status of this
    public void changeStatus(Boolean completed) {
        this.completed = completed;
    }

    // EFFECTS: returns the date
    public String getDate() {
        return this.date;
    }

    // EFFECTS: returns the note
    public String getNote() {
        return this.note;
    }
}
