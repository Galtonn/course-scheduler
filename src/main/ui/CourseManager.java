package ui;

import model.Assignment;
import model.Course;
import model.CourseList;
import model.EventLog;
import model.Task;
import model.Event;
import persistence.JsonReader;
import persistence.JsonWriter;
import persistence.Writable;

import javax.swing.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// Represents the main frame that manages everything to do courses
public class CourseManager extends JFrame implements Writable {
    private JPanel mainPanel;
    private JPanel coursePanel;
    private JPanel detailPanel;
    private Calendar calendarPanel;
    private JLabel courseLabel;
    private JPanel tasksAssignmentsPanel;
    private JScrollPane tasksAssignmentsScrollPane;
    private JScrollPane courseScrollPane;
    private Course selectedCourse;

    private static final String JSON_STORE = "./data/menu.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private CourseList courseList = new CourseList();

    // EFFECTS: if generateFrame then constructs an initial frame that contains options for courses
    public CourseManager(boolean generateFrame) throws FileNotFoundException {
        if (generateFrame) {
            setTitle("Course Manager");
            setSize(800, 600);
            setDefaultCloseOperation(EXIT_ON_CLOSE);

            mainPanel = new JPanel(new BorderLayout());
            coursePanel = new JPanel();
            // Vertical layout for course buttons
            coursePanel.setLayout(new BoxLayout(coursePanel, BoxLayout.Y_AXIS));
            detailPanel = new JPanel(new BorderLayout());
            tasksAssignmentsPanel = new JPanel();
            // Vertical layout for tasks and assignments
            tasksAssignmentsPanel.setLayout(new BoxLayout(tasksAssignmentsPanel, BoxLayout.Y_AXIS));
            
            // Wrap the panel in a JScrollPane
            tasksAssignmentsScrollPane = new JScrollPane(tasksAssignmentsPanel);
            // Always show vertical scrollbar
            tasksAssignmentsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            // Set preferred height for scrollable area
            tasksAssignmentsScrollPane.setPreferredSize(new Dimension(800, 200));

            // Create JScrollPane for coursePanel to make it scrollable
            courseScrollPane = new JScrollPane(coursePanel);
            courseScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            // Set preferred height for scrollable course list
            courseScrollPane.setPreferredSize(new Dimension(800, 400));

            // Add window closing listener
            addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    for (Event ev : EventLog.getInstance()) {
                        System.out.println(ev);
                    }
                    EventLog.getInstance().clear();
                }
            });

            setupMainMenu();
            setupCalendar();
            add(mainPanel);
            showMainMenu();
            setVisible(true);
        }
    }

    // EFFECTS: sets up the initial main menu with buttons for adding a course, and saving/loading courses
    private void setupMainMenu() throws FileNotFoundException {
        JButton addCourseButton = new JButton("Add Course");
        addCourseButton.addActionListener(e -> addCourse());
        mainPanel.add(courseScrollPane, BorderLayout.CENTER);
        mainPanel.add(addCourseButton, BorderLayout.SOUTH);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");
        saveButton.addActionListener(e -> saveCourses());
        loadButton.addActionListener(e -> loadCourses());
        bottomPanel.add(saveButton);
        bottomPanel.add(loadButton);
        mainPanel.add(bottomPanel, BorderLayout.NORTH);

        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // EFFECTS: displays the main menu on the frame
    private void showMainMenu() {
        mainPanel.setVisible(true);
        detailPanel.setVisible(false);
        refreshCourseList();
    }

    // EFFECTS: displays visual representation of courses currently added
    private void showCourseDetails() {
        mainPanel.setVisible(false);
        detailPanel.setVisible(true);
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses given the course name
    private void addCourse() {
        String courseName = JOptionPane.showInputDialog(this, "Enter Course Name:");
        if (courseName != null && !courseName.trim().isEmpty()) {
            courseList.addCourse(new Course(courseName.trim()));
            refreshCourseList();
        }
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses given the course
    public void addCourse(Course course) {
        courseList.addCourse(course);
    }

    // EFFECTS: refreshes the course list
    private void refreshCourseList() {
        coursePanel.removeAll();
        for (Course course : courseList.getCourses()) {
            JButton courseButton = new JButton(course.getName());
            courseButton.addActionListener(e -> openCourse(course));
            courseButton.setMaximumSize(new Dimension(800, 50));
            coursePanel.add(courseButton);
        }
        coursePanel.revalidate();
        coursePanel.repaint();
    }    

    // EFFECTS: opens a course with its assignments and tasks and a calendar
    private void openCourse(Course course) {
        this.selectedCourse = course;

        // Clear detailPanel content before adding new content
        detailPanel.removeAll();

        // Create new JLabel for course name and back button
        courseLabel = new JLabel("Course: " + course.getName(), JLabel.CENTER);
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> showMainMenu());

        // Re-initialize calendarPanel and set selected course
        calendarPanel.setSelectedCourse(course);
        calendarPanel.setTasksAssignmentsPanel(tasksAssignmentsPanel);

        // Add back button, calendar panel, and tasks/assignments panel to the detailPanel
        detailPanel.add(backButton, BorderLayout.NORTH);
        detailPanel.add(calendarPanel, BorderLayout.CENTER);
        detailPanel.add(tasksAssignmentsScrollPane, BorderLayout.SOUTH);  // Add scrollable panel

        add(detailPanel);
        showCourseDetails();
        refreshTasksAssignments();
    }

    // EFFECTS: refreshes the tasks and assignments in a course
    @SuppressWarnings("methodlength")
    private void refreshTasksAssignments() {
        // Clear the tasks/assignments panel first
        tasksAssignmentsPanel.removeAll();

        // Display tasks
        if (!selectedCourse.getTasks().isEmpty()) {
            tasksAssignmentsPanel.add(Box.createVerticalStrut(10));
            tasksAssignmentsPanel.add(new JLabel("Tasks:"));
            int taskNumber = 1;
            for (Task task : selectedCourse.getTasks()) {
                tasksAssignmentsPanel.add(new JLabel("  Task " + taskNumber + ": " 
                                                    + task.getNote() + " on " + task.getDate()));
                taskNumber++;
            }
        } else {
            tasksAssignmentsPanel.add(new JLabel("No tasks added yet."));
        }

        // Display assignments
        if (!selectedCourse.getAssignments().isEmpty()) {
            tasksAssignmentsPanel.add(Box.createVerticalStrut(10));
            tasksAssignmentsPanel.add(new JLabel("Assignments:"));
            for (Assignment assignment : selectedCourse.getAssignments()) {
                tasksAssignmentsPanel.add(new JLabel("  Assignment: " + assignment.getName()
                                                 + " with description " + assignment.getNote()
                                                 + " and priority " + assignment.getPriority()
                                                 + " and category " + assignment.getCategory()
                                                 + " due on " + assignment.getDate()));
            }
        } else {
            tasksAssignmentsPanel.add(new JLabel("No assignments added yet."));
        }

        tasksAssignmentsPanel.revalidate();
        tasksAssignmentsPanel.repaint();
    }

    // EFFECTS: sets up a calendar for each course
    private void setupCalendar() {
        calendarPanel = new Calendar();
    }

    // EFFECTS: saves courses to menu.json
    private void saveCourses() {
        try {
            jsonWriter.open();
            jsonWriter.write(this);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }
    
    // EFFECTS: loads courses from menu.json
    private void loadCourses() {
        try {
            CourseManager loaded = new CourseManager(false);
            loaded = jsonReader.readCourseManager();
            courseList.setCourses(loaded.getCourses());
            refreshCourseList();
            JOptionPane.showMessageDialog(this, "Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // EFFECTS: returns courses in this menu as a JSON array
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Course c : courseList.getCourses()) {
            jsonArray.put(c.toJson());
        }

        return jsonArray;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("courses", coursesToJson());
        return json;
    }

    public HashSet<Course> getCourses() {
        return courseList.getCourses();
    }
}