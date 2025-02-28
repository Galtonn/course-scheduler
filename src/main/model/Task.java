package model;

import java.util.Objects;

import org.json.JSONObject;

import persistence.Writable;

// A task represents work that needs to be completed
public class Task implements Writable {

    String date;
    String note;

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

    // EFFECTS: returns the date
    public String getDate() {
        return this.date;
    }

    // EFFECTS: returns the note
    public String getNote() {
        return this.note;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("date", this.date);
        json.put("note", this.note);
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
        Task task = (Task) obj;
        return Objects.equals(this.date, task.date)
               && Objects.equals(this.note, task.note);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.note);
    }
}
