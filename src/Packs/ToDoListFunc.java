package Packs;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.*;
import java.util.List;
import java.util.ArrayList;

class ToDoListFunc extends EasySchedFunc {
    private JPanel panel;
    private DefaultListModel<String> listModel;
    private JList<String> list;
    private JTextField input;
    private JButton addButton = new JButton("Add Task");
    private JButton updateButton = new JButton("Update Task");
    private Map<Integer, Map<Integer, List<Task>>> tasksByMonth;
    private CalendarFunc calendarComponent;
    private List<Task> archivedTasks = new ArrayList<>();
    private JButton archiveButton = new JButton("Archive Task");
    private JButton showArchiveButton = new JButton("Show Archive List");
    private JFrame frame;
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;
   
    private ArrayList<String> archives;
    private List<String> achievements = new ArrayList<>();  
    
    
    
    

   
    public ToDoListFunc(CalendarFunc calendarComponent) {
        this.calendarComponent = calendarComponent;
        this.tasksByMonth = new HashMap<>();
        frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        
       
        
        
        this.calendarComponent.setCalendarListener(new CalendarFunc.CalendarListener() {
            @Override
            public void onDaySelected(int day) {
                refreshTasksForSelectedMonth();
            }
        });
    }
    

    @Override
    public void initialize() {
        panel = new JPanel(new BorderLayout());
        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);
        input = new JTextField();
        addButton = new JButton("Add Task");
        updateButton = new JButton("Update Task");
        showArchiveButton = new JButton("Show Archive List");
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        achievements = new ArrayList<>();
        archives = new ArrayList<>();
        
        
        JButton addButton = new JButton("Add Task");
        addButton.setBackground(new Color(0, 106, 78)); // Green
        addButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        addButton.setForeground(Color.WHITE);  // White text
        addButton.setFocusPainted(false);
        addButton.setPreferredSize(new Dimension(100, 30));  // Button size
        
        JButton updateButton = new JButton("Update Task");
        updateButton.setBackground(new Color(0, 106, 78)); // Green
        updateButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        updateButton.setForeground(Color.WHITE);  // White text
        updateButton.setFocusPainted(false);
        updateButton.setPreferredSize(new Dimension(120, 30));  // Button size
        
        
         

        
        panel = new JPanel();
        panel.setBackground(new Color(109, 129, 150)); 
        panel.setLayout(new BorderLayout());
        
        JScrollPane scrollPane = new JScrollPane(taskList);
        JButton doneButton = new JButton("Done Task");
        doneButton.setBackground(new Color(102, 153, 204)); // Yellow
        doneButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        doneButton.setForeground(Color.WHITE);  // White text
        doneButton.setFocusPainted(false);
        doneButton.setPreferredSize(new Dimension(110, 30)); 
       
        JButton showAchievementsButton = new JButton("Show Achievement List");
        showAchievementsButton.setBackground(new Color(102, 153, 204)); // Yellow
        showAchievementsButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        showAchievementsButton.setForeground(Color.WHITE);  // White text
        showAchievementsButton.setFocusPainted(false);
        showAchievementsButton.setPreferredSize(new Dimension(150, 30)); 
        
        JButton archiveButton = new JButton("Archive Task");
        archiveButton.setBackground(new Color(179, 27, 27)); // Red
        archiveButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        archiveButton.setForeground(Color.WHITE);  // White text
        archiveButton.setFocusPainted(false);
        archiveButton.setPreferredSize(new Dimension(110, 30)); 
        
        JButton showArchiveButton = new JButton("Show Archive List");
        showArchiveButton.setBackground(new Color(179, 27, 27)); // Red
        showArchiveButton.setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        showArchiveButton.setForeground(Color.WHITE);  // White text
        showArchiveButton.setFocusPainted(false);
        showArchiveButton.setPreferredSize(new Dimension(150, 30));  // Button size
        

        JTextArea toDoListTextArea = new JTextArea();
        toDoListTextArea.setBackground(new Color(109, 129, 150));
        toDoListTextArea.setForeground(Color.WHITE); 
        toDoListTextArea.setLineWrap(true);
        toDoListTextArea.setWrapStyleWord(true);
        toDoListTextArea.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60)); 
       


        SpinnerNumberModel startHourModel = new SpinnerNumberModel(1, 1, 12, 1);
        JSpinner startHourSpinner = new JSpinner(startHourModel);

        SpinnerNumberModel startMinuteModel = new SpinnerNumberModel(0, 0, 59, 1);
        JSpinner startMinuteSpinner = new JSpinner(startMinuteModel);

        JComboBox<String> startAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

        SpinnerNumberModel endHourModel = new SpinnerNumberModel(1, 1, 12, 1);
        JSpinner endHourSpinner = new JSpinner(endHourModel);

        SpinnerNumberModel endMinuteModel = new SpinnerNumberModel(0, 0, 59, 1);
        JSpinner endMinuteSpinner = new JSpinner(endMinuteModel);

        JComboBox<String> endAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

       
        JComboBox<String> monthSelector = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", 
                                                                   "July", "August", "September", "October", "November", "December"});
        JTextField dayField = new JTextField(2);
        JTextField yearField = new JTextField(4);

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        timePanel.add(new JLabel("Starting Time:"));
        timePanel.add(startHourSpinner);
        timePanel.add(new JLabel(":"));
        timePanel.add(startMinuteSpinner);
        timePanel.add(startAmPmSelector);

        timePanel.add(new JLabel("Until"));

        timePanel.add(endHourSpinner);
        timePanel.add(new JLabel(":"));
        timePanel.add(endMinuteSpinner);
        timePanel.add(endAmPmSelector);
        
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datePanel.add(new JLabel("Month:"));
        datePanel.add(monthSelector);
        datePanel.add(new JLabel("Day:"));
        datePanel.add(dayField);
        datePanel.add(new JLabel("Year:"));
        datePanel.add(yearField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(doneButton);
        buttonPanel.add(showAchievementsButton);
        buttonPanel.add(archiveButton);
        buttonPanel.add(showArchiveButton);
        frame.add(scrollPane, BorderLayout.CENTER);
        
        frame.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(buttonPanel, BorderLayout.NORTH);
    
        

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.EAST);
        frame.add(inputPanel, BorderLayout.NORTH);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(inputPanel, BorderLayout.NORTH);
        southPanel.add(timePanel, BorderLayout.SOUTH);
        

        JLabel toDoListLabel = new JLabel("To-Do List", JLabel.CENTER);
        toDoListLabel.setForeground(Color.WHITE); 
        panel.add(toDoListLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        panel.add(southPanel, BorderLayout.SOUTH);
       
        

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedMonth = calendarComponent.getSelectedMonth();
                int selectedDay = calendarComponent.getSelectedDay();  
                int selectedYear = calendarComponent.getSelectedYear();  

                if (selectedMonth == -1 || selectedDay == -1 || selectedYear == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a date first!", "No Date Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String taskName = input.getText().trim();
                if (taskName.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "Task name cannot be empty!", "Empty Task", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int startHour = (int) startHourSpinner.getValue();
                int startMinute = (int) startMinuteSpinner.getValue();
                String startAmPm = (String) startAmPmSelector.getSelectedItem();

                int endHour = (int) endHourSpinner.getValue();
                int endMinute = (int) endMinuteSpinner.getValue();
                String endAmPm = (String) endAmPmSelector.getSelectedItem();

                String startTime = String.format("%d:%02d %s", startHour, startMinute, startAmPm);
                String endTime = String.format("%d:%02d %s", endHour, endMinute, endAmPm);

                String monthName = getMonthName(selectedMonth);  

                String fullTask = String.format("   %s (From %s Until %s), %s %d, %d", taskName, startTime, endTime, monthName, selectedDay, selectedYear);

                tasksByMonth.putIfAbsent(selectedYear, new HashMap<>());
                tasksByMonth.get(selectedYear).putIfAbsent(selectedMonth, new ArrayList<>());
                tasksByMonth.get(selectedYear).get(selectedMonth).add(new Task(fullTask));

                refreshTasksForSelectedMonth();
                try {
                    Clip clip = AudioSystem.getClip();
                    clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\notify.wav")));
                    clip.start(); 
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                input.setText("");
            }
        });
        
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedYear = calendarComponent.getSelectedYear();
                int selectedMonth = calendarComponent.getSelectedMonth();
                int selectedIndex = list.getSelectedIndex();
                try {
                    Clip clip = AudioSystem.getClip();
                    clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Windows Unlock.wav")));
                    clip.start(); 
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
        
                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a task to update!", "No Task Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Task selectedTask = tasksByMonth.get(selectedYear).get(selectedMonth).get(selectedIndex);
                if (selectedTask == null) {
                    JOptionPane.showMessageDialog(panel, "Selected task is null!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int response = JOptionPane.showConfirmDialog(panel, "Do you want to update this task?", "Update Task", JOptionPane.YES_NO_OPTION);
                if (response == JOptionPane.YES_OPTION) {
                    JTextField dayField = new JTextField(2);
                    dayField.setText(String.valueOf(selectedTask.getDay()));

                    JTextField taskNameField = new JTextField(20);
                    taskNameField.setText(""); 

                    JSpinner startHourSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));
                    JSpinner startMinuteSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));
                    JComboBox<String> startAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

                    JSpinner endHourSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 12, 1));
                    JSpinner endMinuteSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 59, 1));
                    JComboBox<String> endAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

                    JPanel updatePanel = new JPanel(new GridLayout(0, 2, 5, 2)); 
                    updatePanel.add(new JLabel("New Task Name:"));
                    updatePanel.add(taskNameField);
                    updatePanel.add(new JLabel(" "));
                    updatePanel.add(new JLabel(" ")); 

                    updatePanel.add(new JLabel("New Day:"));
                    updatePanel.add(dayField);
                    updatePanel.add(new JLabel(" "));
                    updatePanel.add(new JLabel(" ")); 

                    updatePanel.add(new JLabel("Starting Time:"));
                    updatePanel.add(new JPanel(new GridLayout(1, 3, 5, 0)) {{
                        add(startHourSpinner);
                        add(startMinuteSpinner);
                        add(startAmPmSelector);
                    }});

                    updatePanel.add(new JLabel("Ending Time:"));
                    updatePanel.add(new JPanel(new GridLayout(1, 3, 5, 0)) {{
                        add(endHourSpinner);
                        add(endMinuteSpinner);
                        add(endAmPmSelector);
                    }});

                    int option = JOptionPane.showConfirmDialog(panel, updatePanel, "Update Task", JOptionPane.OK_CANCEL_OPTION);
                    if (option == JOptionPane.OK_OPTION) {
                        String updatedTaskName = taskNameField.getText().trim();
                        String updatedDay = dayField.getText().trim();

                        if (updatedTaskName.isEmpty() || updatedDay.isEmpty()) {
                            JOptionPane.showMessageDialog(panel, "Please enter valid task details!", "Invalid Input", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        int newDay = Integer.parseInt(updatedDay);

                        int startHour = (int) startHourSpinner.getValue();
                        int startMinute = (int) startMinuteSpinner.getValue();
                        String startAmPm = (String) startAmPmSelector.getSelectedItem();

                        int endHour = (int) endHourSpinner.getValue();
                        int endMinute = (int) endMinuteSpinner.getValue();
                        String endAmPm = (String) endAmPmSelector.getSelectedItem();

                        String startTime = String.format("%d:%02d %s", startHour, startMinute, startAmPm);
                        String endTime = String.format("%d:%02d %s", endHour, endMinute, endAmPm);

                        String updatedTask = String.format("   %s (From %s Until %s), %s %d, %d",
                                updatedTaskName, startTime, endTime, getMonthName(selectedMonth), newDay, selectedYear);

                        tasksByMonth.get(selectedYear).get(selectedMonth).get(selectedIndex).setName(updatedTask);
                        refreshTasksForSelectedMonth();
                    }
                }
            }
        });
        
        doneButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = list.getSelectedIndex();  
                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a task to mark as done!", "No Task Selected", JOptionPane.WARNING_MESSAGE);
                    return;  
                }

              
                int selectedYear = calendarComponent.getSelectedYear();  
                int selectedMonth = calendarComponent.getSelectedMonth();  
               
                
                Task taskToMarkDone = tasksByMonth.get(selectedYear).get(selectedMonth).get(selectedIndex);
                
                
                achievements.add(taskToMarkDone.getName());

            
                System.out.println("Achievements: " + achievements);

               
                tasksByMonth.get(selectedYear).get(selectedMonth).remove(taskToMarkDone);
                
               
                refreshTasksForSelectedMonth();
                
               
                try {
                    Clip clip = AudioSystem.getClip();
                    clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\tada.wav")));
                    clip.start(); 
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                
               
                JOptionPane.showMessageDialog(panel,"Congratulations you completed the task!!!", "Task Completed", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        
        showAchievementsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               
            	 StringBuilder achievementsText = new StringBuilder("Achievements:\n");
            	 try {
                     Clip clip = AudioSystem.getClip();
                     clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Windows Unlock.wav")));
                     clip.start(); 
                 } catch (Exception ex) {
                     ex.printStackTrace();
                 }
         
                if (achievements.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "No achievements yet.", "Achievements", JOptionPane.INFORMATION_MESSAGE);
                } else {
                         for (String achievement : achievements) {
                        achievementsText.append(achievement).append("\n");  
                         }
                
                    
           
                    JOptionPane.showMessageDialog(panel, achievementsText.toString(), "Achievements", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
            }
        });





        archiveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = list.getSelectedIndex();
                if (selectedIndex == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a task to archive!", "No Task Selected", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int selectedYear = calendarComponent.getSelectedYear();
                int selectedMonth = calendarComponent.getSelectedMonth();
                
               
                Task taskToArchive = tasksByMonth.get(selectedYear).get(selectedMonth).get(selectedIndex);
                archivedTasks.add(taskToArchive);
                
               
                tasksByMonth.get(selectedYear).get(selectedMonth).remove(taskToArchive);
                
                
                refreshTasksForSelectedMonth();
                
                try {
                    Clip clip = AudioSystem.getClip();
                    clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\chimes.wav")));
                    clip.start(); 
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                JOptionPane.showMessageDialog(panel,"Task has been moved to Archive List!", "Task Completed", JOptionPane.INFORMATION_MESSAGE);
            }
            
        });
        
        showArchiveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               
                StringBuilder archivedTaskNames = new StringBuilder("");
                
                if (archivedTasks.isEmpty()) {
                    archivedTaskNames.append("No archived tasks available.");
                } else {
                    for (Task archivedTask : archivedTasks) {
                        archivedTaskNames.append(archivedTask.getName()).append("\n");
                    }
                }
                
                try {
                    Clip clip = AudioSystem.getClip();
                    clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Windows Unlock.wav")));
                    clip.start(); 
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                
                
            }
            
            
            
        });

        
       
        
    }
    private void showUpdateDialog(Task taskToUpdate) {
        
        JPanel updatePanel = new JPanel();
        updatePanel.setLayout(new BoxLayout(updatePanel, BoxLayout.Y_AXIS));  


        JTextField taskNameField = new JTextField(taskToUpdate.getName(), 20);
        updatePanel.add(new JLabel("Task Name:"));
        updatePanel.add(taskNameField);

       
        SpinnerNumberModel startHourModel = new SpinnerNumberModel(1, 1, 12, 1);
        JSpinner startHourSpinner = new JSpinner(startHourModel);
        SpinnerNumberModel startMinuteModel = new SpinnerNumberModel(0, 0, 59, 1);
        JSpinner startMinuteSpinner = new JSpinner(startMinuteModel);
        JComboBox<String> startAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

        SpinnerNumberModel endHourModel = new SpinnerNumberModel(1, 1, 12, 1);
        JSpinner endHourSpinner = new JSpinner(endHourModel);
        SpinnerNumberModel endMinuteModel = new SpinnerNumberModel(0, 0, 59, 1);
        JSpinner endMinuteSpinner = new JSpinner(endMinuteModel);
        JComboBox<String> endAmPmSelector = new JComboBox<>(new String[]{"AM", "PM"});

        updatePanel.add(new JLabel("Starting Time:"));
        updatePanel.add(startHourSpinner);
        updatePanel.add(new JLabel(":"));
        updatePanel.add(startMinuteSpinner);
        updatePanel.add(startAmPmSelector);
        updatePanel.add(new JLabel("Until:"));
        updatePanel.add(endHourSpinner);
        updatePanel.add(new JLabel(":"));
        updatePanel.add(endMinuteSpinner);
        updatePanel.add(endAmPmSelector);

        
        JComboBox<String> monthSelector = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June", 
                                                                       "July", "August", "September", "October", "November", "December"});
        JTextField dayField = new JTextField(2);
        JTextField yearField = new JTextField(4);

        updatePanel.add(new JLabel("Month:"));
        updatePanel.add(monthSelector);
        updatePanel.add(new JLabel("Day:"));
        updatePanel.add(dayField);
        updatePanel.add(new JLabel("Year:"));
        updatePanel.add(yearField);

        
        JButton saveButton = new JButton("Save Changes");
        updatePanel.add(saveButton);

       
        JDialog updateDialog = new JDialog();
        updateDialog.setTitle("Update Task");
        updateDialog.setSize(400, 400);
        updateDialog.setModal(true);  
        updateDialog.setLocationRelativeTo(panel); 

        updateDialog.getContentPane().add(updatePanel);

       
        updateDialog.setVisible(true);

       
        saveButton.addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        	   
        	    String updatedTaskName = taskNameField.getText().trim();
        	    int updatedStartHour = (int) startHourSpinner.getValue();
        	    int updatedStartMinute = (int) startMinuteSpinner.getValue();
        	    String updatedStartAmPm = (String) startAmPmSelector.getSelectedItem();
        	    int updatedEndHour = (int) endHourSpinner.getValue();
        	    int updatedEndMinute = (int) endMinuteSpinner.getValue();
        	    String updatedEndAmPm = (String) endAmPmSelector.getSelectedItem();
        	    String updatedMonth = (String) monthSelector.getSelectedItem();
        	    int updatedDay;
        	    int updatedYear;

        	    try {
        	        updatedDay = Integer.parseInt(dayField.getText().trim());
        	        updatedYear = Integer.parseInt(yearField.getText().trim());
        	    } catch (NumberFormatException ex) {
        	        JOptionPane.showMessageDialog(updateDialog, "Invalid date entered!", "Error", JOptionPane.ERROR_MESSAGE);
        	        return;
        	    }

        	   
        	    String startTime = String.format("%d:%02d %s", updatedStartHour, updatedStartMinute, updatedStartAmPm);
        	    String endTime = String.format("%d:%02d %s", updatedEndHour, updatedEndMinute, updatedEndAmPm);

        	    
        	    String updatedTaskDetails = String.format("   %s (From %s Until %s), %s %d, %d",
        	        updatedTaskName, startTime, endTime, updatedMonth, updatedDay, updatedYear);
        	    taskToUpdate.setName(updatedTaskDetails);

        	    
        	    int updatedMonthIndex = monthSelector.getSelectedIndex();
        	    int selectedYear = calendarComponent.getSelectedYear();
        	    int selectedMonth = calendarComponent.getSelectedMonth();
        	    tasksByMonth.get(selectedYear).get(selectedMonth).remove(taskToUpdate); 
        	    tasksByMonth.putIfAbsent(updatedYear, new HashMap<>());
        	    tasksByMonth.get(updatedYear).putIfAbsent(updatedMonthIndex, new ArrayList<>());
        	    tasksByMonth.get(updatedYear).get(updatedMonthIndex).add(taskToUpdate);

        	   
        	    refreshTasksForSelectedMonth();
        	    updateDialog.dispose();
        	}
        });
    }
    public JPanel getPanel() {
        return panel; 
    }

    private void refreshTasksForSelectedMonth() {
    	
    	List<Task> tasks = new ArrayList<>();  
        listModel.clear();
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Task task : tasks) {
            model.addElement(task.getName()); 
        }
        taskList.setModel(model);

        int selectedMonth = calendarComponent.getSelectedMonth();
        int selectedYear = calendarComponent.getSelectedYear();

        if (tasksByMonth.containsKey(selectedYear) && tasksByMonth.get(selectedYear).containsKey(selectedMonth)) {
            for (Task task : tasksByMonth.get(selectedYear).get(selectedMonth)) {
                listModel.addElement(task.getName());
            }
            
        }
        System.out.println("Archived Tasks:");
        for (Task archivedTask : archivedTasks) {
            System.out.println(archivedTask.getName());
        }
    }

    private String getMonthName(int month) {
        String[] monthNames = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        return monthNames[month];
    }
    
}