package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.util.*;

public class Calendar extends JFrame {
    private JTable calendarTable;
    private DefaultTableModel calendarModel;
    private JLabel monthLabel;
    private YearMonth currentYearMonth;

    public Calendar() {
        setTitle("Simple Calendar with Tasks");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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

        // Calendar Table
        String[] columns = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        calendarModel = new DefaultTableModel(null, columns);
        calendarTable = new JTable(calendarModel);
        calendarTable.setCellSelectionEnabled(true);
        calendarTable.setDefaultEditor(Object.class, null); // Make cells non-editable

        calendarTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = calendarTable.getSelectedRow();
                int col = calendarTable.getSelectedColumn();
                Object dayValue = calendarTable.getValueAt(row, col);
                if (dayValue != null) {
                    LocalDate selectedDate = LocalDate.of(
                              currentYearMonth.getYear(),
                              currentYearMonth.getMonth(),
                              Integer.parseInt(dayValue.toString()));
                }
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(calendarTable), BorderLayout.CENTER);

        refreshCalendar();
        setVisible(true);
    }

    // Refresh calendar view
    private void refreshCalendar() {
        calendarModel.setRowCount(0); // Clear previous data
        monthLabel.setText(currentYearMonth.getMonth() + " " + currentYearMonth.getYear());

        LocalDate firstDay = currentYearMonth.atDay(1);
        int startDay = firstDay.getDayOfWeek().getValue() % 7; // Adjust to make Sunday=0
        int daysInMonth = currentYearMonth.lengthOfMonth();

        Object[] week = new Object[7];
        int dayCounter = 1;

        // Fill initial empty cells
        for (int i = 0; i < startDay; i++) {
            week[i] = null;
        }

        // Fill calendar with days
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

    // Change the displayed month
    private void changeMonth(int change) {
        currentYearMonth = currentYearMonth.plusMonths(change);
        refreshCalendar();
    }
}
