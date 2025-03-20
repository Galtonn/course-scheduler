package ui;

import model.Assignment;
import model.Course;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.*;

// represents a calendar that exists inside a course with the option to add assignments and tasks
public class Calendar extends JPanel {
    private JTable calendarTable;
    private DefaultTableModel calendarModel;
    private JLabel monthLabel;
    private YearMonth currentYearMonth;
    private Course selectedCourse;
    private JPanel tasksAssignmentsPanel;

    // EFFECTS: constructs a calendar by displaying the current month, option to navigate between months
    //          and the option to add assignments and tasks on specific dates
    public Calendar() {
        setLayout(new BorderLayout());
        currentYearMonth = YearMonth.now();

        // Top panel for month navigation
        JPanel topPanel = new JPanel();
        JButton prevButton = new JButton("<");
        JButton nextButton = new JButton(">");
        monthLabel = new JLabel("", JLabel.CENTER);
        topPanel.add(prevButton);
        topPanel.add(monthLabel);
        topPanel.add(nextButton);

        prevButton.addActionListener(e -> changeMonth(-1));
        nextButton.addActionListener(e -> changeMonth(1));

        String[] columns = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        calendarModel = new DefaultTableModel(null, columns);
        calendarTable = new JTable(calendarModel);
        calendarTable.setCellSelectionEnabled(true);
        calendarTable.setDefaultEditor(Object.class, null); // Make cells non-editable

        // Add MouseListener to the calendar table to detect clicks
        calendarTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = calendarTable.rowAtPoint(e.getPoint());
                int col = calendarTable.columnAtPoint(e.getPoint());

                // Ensure the clicked cell has a valid date (i.e., not null)
                Object dayValue = calendarTable.getValueAt(row, col);
                if (dayValue != null && selectedCourse != null) {
                    int day = Integer.parseInt(dayValue.toString());
                    LocalDate selectedDate = LocalDate.of(
                            currentYearMonth.getYear(),
                            currentYearMonth.getMonth(),
                            day);
                    showAddOptions(selectedDate, row, col);
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(calendarTable), BorderLayout.CENTER);

        refreshCalendar();
    }

    // MODIFIES: selectedCourse
    // EFFECTS: sets the current course that you are in to given course
    public void setSelectedCourse(Course course) {
        this.selectedCourse = course;
    }

    // MODIFIES: tasksAssignmentsPanel
    // EFFECTS: sets the panel containing tasks and assignments to the given panel
    public void setTasksAssignmentsPanel(JPanel panel) {
        this.tasksAssignmentsPanel = panel;
    }

    // EFFECTS: displays the options for adding a task or assignment
    private void showAddOptions(LocalDate date, int row, int col) {
        JPanel panel = new JPanel();
        JButton addAssignmentButton = new JButton("Add Assignment");
        JButton addTaskButton = new JButton("Add Task");

        addAssignmentButton.addActionListener(e -> addAssignment(date, row, col));
        addTaskButton.addActionListener(e -> addTask(date, row, col));

        panel.add(addAssignmentButton);
        panel.add(addTaskButton);

        // Display dialog with options for adding task/assignment
        JOptionPane.showMessageDialog(this, panel, "Select Task/Assignment", JOptionPane.PLAIN_MESSAGE);
    }

    // MODIFIES: selectedCourse
    // EFFECTS: prompts the user for a name, description, priority, and category and adds a new assignment of those
    //          properties to selectedCourse's assignments
    private void addAssignment(LocalDate date, int row, int col) {
        JTextField nameField = new JTextField(20);
        JTextField descriptionField = new JTextField(20);
        JTextField priorityField = new JTextField(20);
        JTextField categoryField = new JTextField(20);

        JPanel assignmentPanel = new JPanel();
        assignmentPanel.setLayout(new GridLayout(5, 2));
        assignmentPanel.add(new JLabel("Assignment Name:"));
        assignmentPanel.add(nameField);
        assignmentPanel.add(new JLabel("Description:"));
        assignmentPanel.add(descriptionField);
        assignmentPanel.add(new JLabel("Priority:"));
        assignmentPanel.add(priorityField);
        assignmentPanel.add(new JLabel("Category:"));
        assignmentPanel.add(categoryField);

        int result = JOptionPane.showConfirmDialog(this, assignmentPanel, "Add Assignment", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String description = descriptionField.getText();
            String priority = priorityField.getText();
            String category = categoryField.getText();

            Assignment assignment = new Assignment(name, description, date.toString(), priority, category);
            selectedCourse.addAssignment(assignment);
            highlightSelectedDate(row, col);
        }
        refreshTasksAssignments();
    }

    // MODIFIES: selectedCourse
    // EFFECTS: prompts the user for a task note and adds a new task of that property to selectedCourse's tasks
    private void addTask(LocalDate date, int row, int col) {
        JTextField noteField = new JTextField(20);

        JPanel taskPanel = new JPanel();
        taskPanel.setLayout(new GridLayout(2, 2));
        taskPanel.add(new JLabel("Task Note:"));
        taskPanel.add(noteField);

        int result = JOptionPane.showConfirmDialog(this, taskPanel, "Add Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String note = noteField.getText();
            Task task = new Task(date.toString(), note);
            selectedCourse.addTask(task);
            highlightSelectedDate(row, col);
        }
        refreshTasksAssignments();
    }

    // EFFECTS: refreshes the tasks and assignments in the selectedCourse
    private void refreshTasksAssignments() {
        tasksAssignmentsPanel.removeAll();
        for (Task task : selectedCourse.getTasks()) {
            tasksAssignmentsPanel.add(new JLabel("Task: " + task.getNote() + " on " + task.getDate()));
        }
        for (Assignment assignment : selectedCourse.getAssignments()) {
            tasksAssignmentsPanel.add(new JLabel("  Assignment: " + assignment.getName() + " with description " + assignment.getNote() 
                                                 + " and priority " + assignment.getPriority() + " and category "
                                                 + assignment.getCategory() + " due on " + assignment.getDate()));
        }
        tasksAssignmentsPanel.revalidate();
        tasksAssignmentsPanel.repaint();
    }

    // EFFECTS: highlights the date that the cursor selects
    private void highlightSelectedDate(int row, int col) {
        // Highlight the selected date on the calendar
        calendarTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        calendarTable.setCellSelectionEnabled(true);
        calendarTable.changeSelection(row, col, false, false); // Highlight selected date
        calendarTable.repaint(); // Refresh the table view
    }

    // EFFECTS: refreshes the entire calendar
    private void refreshCalendar() {
        calendarModel.setRowCount(0);
        monthLabel.setText(currentYearMonth.getMonth() + " " + currentYearMonth.getYear());

        LocalDate firstDay = currentYearMonth.atDay(1);
        int startDay = firstDay.getDayOfWeek().getValue() % 7;
        int daysInMonth = currentYearMonth.lengthOfMonth();

        Object[] week = new Object[7];
        int dayCounter = 1;

        for (int i = 0; i < startDay; i++) {
            week[i] = null;
        }

        for (int i = startDay; i < 7; i++) {
            week[i] = dayCounter++;
        }
        calendarModel.addRow(week);

        while (dayCounter <= daysInMonth) {
            week = new Object[7];
            for (int i = 0; i < 7; i++) {
                if (dayCounter <= daysInMonth) {
                    week[i] = dayCounter++;
                }
            }
            calendarModel.addRow(week);
        }
    }

    // EFFECTS: changes the current month given a number representing the new month
    private void changeMonth(int change) {
        currentYearMonth = currentYearMonth.plusMonths(change);
        refreshCalendar();
    }

    public int getSelectedRow() {
        return calendarTable.getSelectedRow();
    }

    public int getSelectedColumn() {
        return calendarTable.getSelectedColumn();
    }

    public YearMonth getCurrentYearMonth() {
        return currentYearMonth;
    }

    public Object getValueAt(int row, int column) {
        return calendarTable.getValueAt(row, column);
    }
}