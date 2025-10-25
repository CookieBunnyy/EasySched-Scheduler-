package Packs;

import javax.swing.*;
import java.awt.*;

public class EasySchedMain {
    private JFrame frame;

    public EasySchedMain() {
        // Set up the frame for the EasySchedMain
        frame = new JFrame("EasySchedMain - Schedule Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1520, 480); // Adjusted height for better display
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null); // Center the window

        // Set the dark gray background for the frame
        frame.getContentPane().setBackground(new Color(50, 50, 50));

        // Initialize Calendar and ToDo List Components
        CalendarFunc calendarComponent = new CalendarFunc();
        calendarComponent.initialize();

        ToDoListFunc toDoListComponent = new ToDoListFunc(calendarComponent);
        toDoListComponent.initialize();

        // Create a Split Pane to organize Calendar and To-Do List side by side
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, calendarComponent.getPanel(), toDoListComponent.getPanel());
        splitPane.setDividerLocation(600);

        // Control Panel (you can add buttons, etc. here later)
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(50, 50, 50)); // Dark gray control panel background
        controlPanel.setLayout(new FlowLayout(FlowLayout.RIGHT)); // Add elements aligned to the right

        // Example button in the control panel
       
        // Add components to the frame
        frame.add(splitPane, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);

        // Set frame visible
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // First show the HomeFrame
            new HomeFrame();
        });
    }
}

