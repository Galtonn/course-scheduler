package persistence;

import model.Assignment;
import model.Course;
import model.Task;
import ui.CourseManager;
import ui.Menu;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// SOURCE: JSON Serialization Demo

// Represents a reader that reads menu from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads menu from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Menu read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseMenu(jsonObject);
    }

    // EFFECTS: reads CourseManager from file and returns it;
    // throws IOException if an error occurs reading data from file
    public CourseManager readCourseManager() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCourseManager(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses menu from JSON object and returns it
    private Menu parseMenu(JSONObject jsonObject) throws FileNotFoundException {
        Menu mn = new Menu();
        addCourses(mn, jsonObject);
        return mn;
    }

    // EFFECTS: parses CourseManager from JSON object and returns it
    private CourseManager parseCourseManager(JSONObject jsonObject) throws FileNotFoundException {
        CourseManager cm = new CourseManager(false);
        addCoursesCourseManager(cm, jsonObject);
        return cm;
    }

    // MODIFIES: mn
    // EFFECTS: parses courses from JSON object and adds them to menu
    private void addCourses(Menu mn, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("courses");
        for (Object json : jsonArray) {
            JSONObject nextCourse = (JSONObject) json;
            addCourse(mn, nextCourse);
        }
    }

    // MODIFIES: cm
    // EFFECTS: parses courses from JSON object and adds them to CourseManager
    private void addCoursesCourseManager(CourseManager cm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("courses");
        for (Object json : jsonArray) {
            JSONObject nextCourse = (JSONObject) json;
            addCourse(cm, nextCourse);
        }
    }

    // MODIFIES: mn
    // EFFECTS: parses course from JSON object and adds it to menu
    private void addCourse(Menu mn, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Course course = new Course(name);
    
        addAssignmentsToCourse(course, jsonObject.getJSONArray("assignments"));
        addTasksToCourse(course, jsonObject.getJSONArray("tasks"));
    
        mn.addCourse(course);
    }

    // MODIFIES: cm
    // EFFECTS: parses course from JSON object and adds it to CourseManager
    private void addCourse(CourseManager cm, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Course course = new Course(name);
    
        addAssignmentsToCourse(course, jsonObject.getJSONArray("assignments"));
        addTasksToCourse(course, jsonObject.getJSONArray("tasks"));
    
        cm.addCourse(course);
    }
    
    // MODIFIES: course
    // Parses assignments from JSON and adds them to the course
    private void addAssignmentsToCourse(Course course, JSONArray assignmentsArray) {
        for (int i = 0; i < assignmentsArray.length(); i++) {
            JSONObject assignmentObj = assignmentsArray.getJSONObject(i);
            String name = assignmentObj.getString("name");
            String note = assignmentObj.getString("note");
            String date = assignmentObj.getString("date");
            String priority = assignmentObj.getString("priority");
            String category = assignmentObj.getString("category");
            int grade = assignmentObj.getInt("grade");
            Assignment assignment = new Assignment(name, note, date, priority, category);
            assignment.changeGrade(grade);
            course.addAssignment(assignment);
        }
    }
    
    // MODIFIES: course
    // Parses tasks from JSON and adds them to the course
    private void addTasksToCourse(Course course, JSONArray tasksArray) {
        for (int i = 0; i < tasksArray.length(); i++) {
            JSONObject taskObj = tasksArray.getJSONObject(i);
            String date = taskObj.getString("date");
            String note = taskObj.getString("note");
            Task task = new Task(date, note);
            course.addTask(task);
        }
    }
}