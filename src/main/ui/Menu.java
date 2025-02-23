package ui;

import java.util.HashSet;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Course;
import model.Assignment;
import model.Task;
import persistence.JsonReader;
import persistence.JsonWriter;
import persistence.Writable;
import exceptions.NotInRangeException;

// Represents the main menu which opens when the program is first run
public class Menu implements Writable {

    private static final String JSON_STORE = "./data/menu.json";
    private static HashSet<Course> courses;
    private Scanner sc;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates initial menu when the program run with no courses and prompt
    public Menu() throws FileNotFoundException {
        courses = new HashSet<Course>();
        sc = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        coursePrompt();
    }

    // EFFECTS: creates menu with no courses
    public Menu(String placeHolder) throws FileNotFoundException {
        courses = new HashSet<Course>();
        sc = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // MODIFIES: courses
    // EFFECTS: asks the user if they want to exit the program, add a course, delete a course, or edit existing course
    @SuppressWarnings("methodlength")
    private void coursePrompt() {
        while (true) {
            printMainMenu();
            String ans = sc.next();
            if (ans.equals("A")) {
                addCoursePrompt();
            } else if (ans.equals("B")) {
                deleteCoursePrompt();
            } else if (ans.equals("C")) {
                editCoursePrompt();
            } else if (ans.equals("D")) {
                viewCoursesPrompt();
            } else if (ans.equals("E")) {
                saveMenu();
            } else if (ans.equals("F")) {
                loadMenu();
            } else if (ans.equals("G")) {
                System.out.println("-----------------------------------------------------");
                System.out.println("Have a nice day!");
                break;
            } else {
                System.out.println("-----------------------------------------------------");
                System.out.println("Invalid option. Please try again!");
            }
        }
    }
    
    // EFFECTS: prints the main menu of options
    private void printMainMenu() {
        System.out.println("-----------------------------------------------------");
        System.out.println("Welcome to your personal scheduler!");
        System.out.println("-----------------------------------------------------");
        System.out.println("Here are your options:");
        System.out.println("A) Add a new course");
        System.out.println("B) Delete a course");
        System.out.println("C) Edit existing course");
        System.out.println("D) View courses so far");
        System.out.println("E) Save courses");
        System.out.println("F) Load courses");
        System.out.println("G) Exit the program");
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter a letter corresponding to an option");
        System.out.println("-----------------------------------------------------");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for course name and adds the course
    private void addCoursePrompt() {
        System.out.println("-----------------------------------------------------");
        System.out.println("What is the name of the course to add?");
        System.out.println("-----------------------------------------------------");
        String n = sc.next();
        addCourse(n);
        System.out.println("-----------------------------------------------------");
        System.out.println("Added!");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for course name and deletes the course
    private void deleteCoursePrompt() {
        System.out.println("-----------------------------------------------------");
        System.out.println("What is the name of the course to delete?");
        System.out.println("-----------------------------------------------------");
        String n = sc.next();
        deleteCourse(n);
        System.out.println("-----------------------------------------------------");
        System.out.println("Deleted (if the name wasn't found, nothing was done)!");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for course name and presents options for editing the course
    private void editCoursePrompt() {
        System.out.println("-----------------------------------------------------");
        System.out.println("What is the name of the course?");
        System.out.println("-----------------------------------------------------");
        String n = sc.next();
        if (!coursesContains(n)) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Course not found! Please try again!");
            return;
        }
        while (true) {
            printCourseEditMenu();
            String ans2 = sc.next();
            if (processCourseEditOption(n, ans2)) {
                break;
            }
        }
    }
    
    // MODIFIES: courses
    // EFFECTS: breaks down the options for editing a course
    private boolean processCourseEditOption(String n, String ans2) {
        if (ans2.equals("A") || ans2.equals("B") || ans2.equals("C")
                || ans2.equals("D") || ans2.equals("E") || ans2.equals("F")) {
            processCourseEditOptionsPart1(n, ans2);
        } else if (ans2.equals("G") || ans2.equals("H") || ans2.equals("I")) {
            if (processCourseEditOptionsPart2(n, ans2)) {
                return true;
            }
        } else {
            System.out.println("-----------------------------------------------------");
            System.out.println("Invalid option. Please try again!");
        }
        return false;
    }
    
    // MODIFIES: courses
    // EFFECTS: edits a course corresponding to the command given
    private void processCourseEditOptionsPart1(String n, String ans2) {
        if (ans2.equals("A")) {
            addAssignmentPrompt(n);
        } else if (ans2.equals("B")) {
            addTaskPrompt(n);
        } else if (ans2.equals("C")) {
            deleteAssignmentPrompt(n);
        } else if (ans2.equals("D")) {
            deleteTaskPrompt(n);
        } else if (ans2.equals("E")) {
            editAssignmentPrompt(n);
        } else if (ans2.equals("F")) {
            editTaskPrompt(n);
        }
    }
    
    // EFFECTS: displays properties of a course corresponding to the command given
    private boolean processCourseEditOptionsPart2(String n, String ans2) {
        if (ans2.equals("G")) {
            viewAssignments(getCourse(n).getAssignments());
        } else if (ans2.equals("H")) {
            viewTasks(getCourse(n).getTasks());
        } else if (ans2.equals("I")) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Returning to courses...");
            return true;
        }
        return false;
    }

    // EFFECTS: displays all assignments created so far
    private void viewAssignments(HashSet<Assignment> assignments) {
        for (Assignment a : assignments) {
            System.out.println("********************************************************");
            System.out.println("Assignment name: " + a.getName());
            System.out.println("Assignment description: " + a.getNote());
            System.out.println("Due date: " + a.getDate());
            System.out.println("Assignment priority: " + a.getPriority());
            System.out.println("Assignment category: " + a.getCategory());
            System.out.println("Assignment grade: " + a.getGrade());
        }
    }

    // EFFECTS: displays all tasks created so far
    private void viewTasks(ArrayList<Task> tasks) {
        int taskNum = 1;
        for (Task t : tasks) {
            System.out.println("********************************************************");
            System.out.println("Task #" + taskNum + ":");
            System.out.println("Note: " + t.getNote());
            System.out.println("Date: " + t.getDate());
            taskNum++;
        }
    }
    
    // EFFECTS: prints the options for editing a course
    private void printCourseEditMenu() {
        System.out.println("-----------------------------------------------------");
        System.out.println("Here are your options:");
        System.out.println("A) Add a new assignment");
        System.out.println("B) Add a new task");
        System.out.println("C) Delete an existing assignment");
        System.out.println("D) Delete an existing task");
        System.out.println("E) Edit an existing assignment");
        System.out.println("F) Edit an existing task");
        System.out.println("G) View assignments");
        System.out.println("H) View tasks");
        System.out.println("I) Return to courses");
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter a letter corresponding to an option");
        System.out.println("-----------------------------------------------------");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for all parameters of an assignment and adds that assignment to course
    private void addAssignmentPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the name of the assignment:");
        System.out.println("-----------------------------------------------------");
        String na = sc.next();
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the description of the assignment:");
        System.out.println("-----------------------------------------------------");
        String d = sc.next();
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the due date of the assignment:");
        System.out.println("-----------------------------------------------------");
        String dd = sc.next();
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the priority of the assignment:");
        System.out.println("-----------------------------------------------------");
        String p = sc.next();
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the category of the assignment:");
        System.out.println("-----------------------------------------------------");
        String ca = sc.next();
        getCourse(courseName).addAssignment(na, d, dd, p, ca);
        System.out.println("-----------------------------------------------------");
        System.out.println("Added assignment!");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for all parameters of a task and adds that task to course
    private void addTaskPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the the note for the task:");
        System.out.println("-----------------------------------------------------");
        String na = sc.next();
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the date of the task:");
        System.out.println("-----------------------------------------------------");
        String dd = sc.next();
        getCourse(courseName).addTask(dd, na);
        System.out.println("-----------------------------------------------------");
        System.out.println("Added task!");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for name of assignment and deletes it
    private void deleteAssignmentPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the name of the assignment to delete:");
        System.out.println("-----------------------------------------------------");
        String na = sc.next();
        getCourse(courseName).removeAssignment(na);
        System.out.println("-----------------------------------------------------");
        System.out.println("Removed assignment (if assignment was not found, nothing was done)!");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for name of task and deletes it
    private void deleteTaskPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the number of the task to delete:");
        System.out.println("-----------------------------------------------------");
        try {
            String na = sc.next();
            int num = Integer.valueOf(na) - 1;
            getCourse(courseName).removeTask(num);
            System.out.println("-----------------------------------------------------");
            System.out.println("Removed task (if task was not found, nothing was done)!");
        } catch (NumberFormatException e) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Value entered is not a number! Please try again");
        }
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for name of assignment and presents options for editing it
    private void editAssignmentPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the name of the assignment:");
        System.out.println("-----------------------------------------------------");
        String na = sc.next();
        if (!getCourse(courseName).hasAssignment(na)) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Name not found. Please try again!");
            return;
        }
        processAssignmentEditOptions(courseName, na);
    }
    
    // MODIFIES: courses
    // EFFECTS: edits an assignment based on input command
    private void processAssignmentEditOptions(String courseName, String na) {
        while (true) {
            printAssignmentEditMenu();
            String op = sc.next();
            if (op.equals("A") || op.equals("B") || op.equals("C")) {
                processAssignmentEditOptionsPart1(courseName, na, op);
            } else {
                processAssignmentEditOptionsPart2(courseName, na, op);
                if (op.equals("G")) {
                    break;
                }
            }
            break;
        }
    }
    
    // MODIFIES: courses
    // EFFECTS: breaks down the options for editing an assignment
    private void processAssignmentEditOptionsPart1(String courseName, String na, String op) {
        System.out.println("-----------------------------------------------------");
        if (op.equals("A")) {
            System.out.println("What is the new name of the assignment?");
            System.out.println("-----------------------------------------------------");
            String nam = sc.next();
            getCourse(courseName).getAssignment(na).changeName(nam);
        } else if (op.equals("B")) {
            System.out.println("What is the new description of the assignment?");
            System.out.println("-----------------------------------------------------");
            String nam = sc.next();
            getCourse(courseName).getAssignment(na).changeNote(nam);
        } else if (op.equals("C")) {
            System.out.println("What is the new due date of the assignment?");
            System.out.println("-----------------------------------------------------");
            String nam = sc.next();
            getCourse(courseName).getAssignment(na).changeDate(nam);
        }
        System.out.println("-----------------------------------------------------");
        System.out.println("Done!");
    }
    
    // MODIFIES: courses
    // EFFECTS: breaks down the options for editing an assignment
    private void processAssignmentEditOptionsPart2(String courseName, String na, String op) {
        System.out.println("-----------------------------------------------------");
        if (op.equals("D")) {
            updateAssignmentField(courseName, na, "What is the new priority of the assignment?", "priority");
        } else if (op.equals("E")) {
            updateAssignmentField(courseName, na, "What is the new category of the assignment?", "category");
        } else if (op.equals("F")) {
            updateAssignmentField(courseName, na, "What is the new grade of the assignment?", "grade");
        } else if (op.equals("G")) {
            System.out.println("Returning to course...");
        } else {
            System.out.println("Invalid option. Please try again!");
        }
    }
    
    // MODIFIES: courses
    // EFFECTS: updates an assignment's field(s) on user prompt
    private void updateAssignmentField(String courseName, String na, String prompt, String field) {
        System.out.println(prompt);
        System.out.println("-----------------------------------------------------");
        String input = sc.next();
        try {
            if (field.equals("grade")) {
                updateGrade(input, courseName, na);
            } else if (field.equals("priority")) {
                getCourse(courseName).getAssignment(na).changePriority(input);
                System.out.println("-----------------------------------------------------");
                System.out.println("Done!");
            } else if (field.equals("category")) {
                getCourse(courseName).getAssignment(na).changeCategory(input);
                System.out.println("-----------------------------------------------------");
                System.out.println("Done!");
            }
        } catch (NotInRangeException e) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Value entered is either greater than 100");
            System.out.println("or less than 0! Please try again");
        }
    }       

    // MODIFIES: courses
    // EFFECTS: updates the grade of an assignement given the grade, course name, and assignment name
    private void updateGrade(String input, String courseName, String assignmentName) throws NotInRangeException {
        try {
            int g = Integer.valueOf(input);
            if (g > 100 || g < 0) {
                throw new NotInRangeException();
            }
            getCourse(courseName).getAssignment(assignmentName).changeGrade(g);
            System.out.println("-----------------------------------------------------");
            System.out.println("Done!");
        } catch (NumberFormatException e) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Value entered is not a number! Please try again");
        }
    }
    
    // EFFECTS: prints the options for editing an assignment
    private void printAssignmentEditMenu() {
        System.out.println("-----------------------------------------------------");
        System.out.println("Here are your options:");
        System.out.println("A) Change assignment name");
        System.out.println("B) Change assignment description");
        System.out.println("C) Change assignment due date");
        System.out.println("D) Change assignment priority");
        System.out.println("E) Change assignment category");
        System.out.println("F) Update assignment grade");
        System.out.println("G) Return to course");
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter a letter corresponding to an option");
        System.out.println("-----------------------------------------------------");
    }
    
    // MODIFIES: courses
    // EFFECTS: prompts for name of task and presents options for editing it
    private void editTaskPrompt(String courseName) {
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter the number of the task:");
        System.out.println("-----------------------------------------------------");
        String na = sc.next();
        try {
            int num = Integer.valueOf(na) - 1;
            if (!getCourse(courseName).hasTask(num)) {
                System.out.println("-----------------------------------------------------");
                System.out.println("Name not found. Please try again!");
                return;
            }
            processTaskEditOptions(courseName, num);
        } catch (NumberFormatException e) {
            System.out.println("-----------------------------------------------------");
            System.out.println("Value entered is not a number! Please try again");
        }
    }
    
    // MODIFIES: courses
    // EFFECTS: edits a task based on input command
    @SuppressWarnings("methodlength")
    private void processTaskEditOptions(String courseName, int num) {
        while (true) {
            printTaskEditMenu();
            String op = sc.next();
            System.out.println("-----------------------------------------------------");
            if (op.equals("A")) {
                System.out.println("What is the new date of the task?");
                System.out.println("-----------------------------------------------------");
                String nam = sc.next();
                getCourse(courseName).getTask(num).changeDate(nam);
                System.out.println("-----------------------------------------------------");
                System.out.println("Done!");
            } else if (op.equals("B")) {
                System.out.println("What is the new note of the task?");
                System.out.println("-----------------------------------------------------");
                String nam = sc.next();
                getCourse(courseName).getTask(num).changeNote(nam);
                System.out.println("-----------------------------------------------------");
                System.out.println("Done!");
            } else if (op.equals("C")) {
                System.out.println("Returning to course...");
                break;
            } else {
                System.out.println("Invalid option. Please try again!");
            }
            break;
        }
    }
    
    // EFFECTS: prints the options for editing a task
    private void printTaskEditMenu() {
        System.out.println("-----------------------------------------------------");
        System.out.println("Here are your options:");
        System.out.println("A) Change task date");
        System.out.println("B) Change task note");
        System.out.println("C) Return to course");
        System.out.println("-----------------------------------------------------");
        System.out.println("Please enter a letter corresponding to an option");
        System.out.println("-----------------------------------------------------");
    }
    
    // EFFECTS: prints the names of all courses
    private void viewCoursesPrompt() {
        System.out.println("-----------------------------------------------------");
        for (Course c : courses) {
            System.out.println(c.getName());
        }
    }  
    
    // EFFECTS: saves the menu to file
    private void saveMenu() {
        try {
            jsonWriter.open();
            jsonWriter.write(this);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads menu from file
    private void loadMenu() {
        try {
            Menu loadedMenu = jsonReader.read();
            courses = loadedMenu.getCourses();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses with the given name
    //          If course added is a duplicate, the new one replaces the old one
    public void addCourse(String name) {
        courses.add(new Course(name));
    }

    // MODIFIES: courses
    // EFFECTS: adds a new course to courses
    //          If course added is a duplicate, the new one replaces the old one
    public void addCourse(Course course) {
        courses.add(course);
    }

    // MODIFIES: courses
    // EFFECTS: deletes a course in courses with the given name or does nothing if its not in the list
    private void deleteCourse(String name) {
        courses.removeIf(Course -> Course.getName().equals(name));
    }

    // EFFECTS: returns true if a course with name could be found in courses, otherwise false
    private Boolean coursesContains(String name) {
        for (Course c : courses) {
            if (c.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // EFFECTS: finds and returns the course that corresponds to the given name, or returns null
    private Course getCourse(String name) {
        for (Course c : courses) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
    }

    // EFFECTS: returns the current number of added courses
    public int numCourses() {
        return courses.size();
    }

    // EFFECT: returns courses
    public HashSet<Course> getCourses() {
        return courses;
    }

    // MODIFIES: courses
    // EFFECT: sets courses to cs
    public static void setCourses(HashSet<Course> cs) {
        courses = cs;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("courses", coursesToJson());
        return json;
    }

    // EFFECTS: returns courses in this menu as a JSON array
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Course c : courses) {
            jsonArray.put(c.toJson());
        }

        return jsonArray;
    }
}