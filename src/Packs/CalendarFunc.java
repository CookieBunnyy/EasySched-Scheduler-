package Packs;
import com.toedter.calendar.JCalendar;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.util.Calendar;

class CalendarFunc extends EasySchedFunc {
    private JPanel panel;
    private JCalendar calendar;
    private int selectedDay;
    private int selectedMonth;
    private int selectedYear;
    private CalendarListener listener;

    public CalendarFunc() {
    	Calendar today = Calendar.getInstance();
    	this.selectedDay = today.get(Calendar.DAY_OF_MONTH);
    	this.selectedMonth = today.get(Calendar.MONTH);
    	this.selectedYear = today.get(Calendar.YEAR);

    }
    
    

    @Override
    public void initialize() {
        panel = new JPanel(new BorderLayout());
        panel = new JPanel();
        panel.setBackground(new Color(109, 129, 150)); // Dark gray background for the panel
        panel.setLayout(new BorderLayout());
        
        calendar = new JCalendar();
        calendar.setPreferredSize(new Dimension(100, 100)); // Set preferred size of the calendar
        calendar.setBackground(new Color(230, 241, 242)); // Dark background for the calendar
        calendar.setForeground(Color.BLACK);
    
        calendar.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if (evt.getPropertyName().equals("calendar")) {
                    Calendar selectedCalendar = calendar.getCalendar();
                    selectedDay = selectedCalendar.get(Calendar.DAY_OF_MONTH);
                    selectedMonth = selectedCalendar.get(Calendar.MONTH);
                    selectedYear = selectedCalendar.get(Calendar.YEAR);

                    if (listener != null) {
                        listener.onDaySelected(selectedDay);
                        try {
                            Clip clip = AudioSystem.getClip();
                            clip.open(AudioSystem.getAudioInputStream(new File("C:\\Windows\\Media\\Speech Misrecognition.wav")));
                            clip.start(); 
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }

                    }
                }
            }
        });

        JLabel selectDayLabel = new JLabel("Select Date", JLabel.CENTER);
        selectDayLabel.setFont(new Font("Arial", Font.BOLD, 16));
        selectDayLabel.setForeground(Color.WHITE);
        selectDayLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        panel.add(selectDayLabel, BorderLayout.NORTH);
        panel.add(calendar, BorderLayout.CENTER);

       
    }
    

    public int getSelectedDay() {
        return selectedDay;
    }

    public void setCalendarListener(CalendarListener listener) {
        this.listener = listener;
    }

    public interface CalendarListener {
        void onDaySelected(int day);
    }

    public JPanel getPanel() {
        return panel;
    }

    public int getSelectedMonth() {
        return selectedMonth;
    }

    public int getSelectedYear() {
        return selectedYear;
    }
    
}
