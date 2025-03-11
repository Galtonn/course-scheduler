package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.util.*;

import model.Assignment;
import model.Course;

public class CourseManager extends JFrame {
    private JPanel coursePanel;
    private JPanel detailPanel;
    private JTable calendarTable;
    private DefaultTableModel calendarModel;
    private JLabel monthLabel;
    private YearMonth currentYearMonth;
    private Course selectedCourse;

    public CourseManager() {
        setTitle("Course Manager with Calendar");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Initialize panels
        coursePanel = new JPanel(new GridLayout(0, 1));
        detailPanel = new JPanel(new BorderLayout());

        // Calendar setup
        currentYearMonth = YearMonth.now();
        calendarModel = new DefaultTableModel(null, new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"});
        calendarTable = new JTable(calendarModel);
        calendarTable.setCellSelectionEnabled(true);
        calendarTable.setDefaultEditor(Object.class, null);

        calendarTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = calendarTable.getSelectedRow();
                int col = calendarTable.getSelectedColumn();
                Object dayValue = calendarTable.getValueAt(row, col);
                if (dayValue != null && selectedCourse != null) {
                    LocalDate selectedDate = LocalDate.of(currentYearMonth.getYear(),
                                             currentYearMonth.getMonth(),
                                             Integer.parseInt(dayValue.toString()));
                }
            }
        });

        // Month navigation
        JPanel topPanel = new JPanel();
        JButton prevButton = new JButton("<");
        JButton nextButton = new JButton(">");
        monthLabel = new JLabel("", JLabel.CENTER);
        topPanel.add(prevButton);
        topPanel.add(monthLabel);
        topPanel.add(nextButton);

        prevButton.addActionListener(e -> changeMonth(-1));
        nextButton.addActionListener(e -> changeMonth(1));

        // Add course button
        JButton addCourseButton = new JButton("Add Course");
        // addCourseButton.addActionListener(e -> addCourse());

        add(coursePanel, BorderLayout.WEST);
        add(detailPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(calendarTable), BorderLayout.SOUTH);
        add(addCourseButton, BorderLayout.EAST);

        refreshCalendar();
        setVisible(true);
    }

    private void changeMonth(int change) {
        currentYearMonth = currentYearMonth.plusMonths(change);
        refreshCalendar();
    }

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
            for (int i = 0; i < 7 && dayCounter <= daysInMonth; i++) {
                week[i] = dayCounter++;
            }
            calendarModel.addRow(week);
        }
    }
}