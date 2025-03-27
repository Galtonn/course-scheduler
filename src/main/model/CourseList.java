package model;

import java.util.HashSet;

// represents a list of courses
public class CourseList {
    
    private HashSet<Course> courses;

    public CourseList() {
        courses = new HashSet<>();
    }

    public HashSet<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        EventLog.getInstance().logEvent(new Event("Added a course with name: " + course.getName()));
    }

    public void setCourses(HashSet<Course> co) {
        courses = co;
    }
}
