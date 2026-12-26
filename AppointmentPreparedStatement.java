
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AppointmentPreparedStatement implements ActionListener {

    JFrame window = new JFrame("Appointment Schedule");

    JLabel heading = new JLabel("Appointment Schedule");
    JLabel patientLabel = new JLabel("Patient Name:");
    JLabel departmentLabel = new JLabel("Department:");
    JLabel dateLabel = new JLabel("Visit Date:");
    JLabel timeLabel = new JLabel("Visit Time:");
    JLabel roomLabel = new JLabel("Room No:");

    JTextField patientInput = new JTextField();
    JTextField departmentInput = new JTextField();
    JTextField dateInput = new JTextField();
    JTextField timeInput = new JTextField();
    JTextField roomInput = new JTextField();

    JButton saveButton = new JButton("Schedule");
    JButton clearButton = new JButton("Reset");

    AppointmentPreparedStatement() {

        window.setSize(500, 500);
        window.setLayout(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(24, 90, 170));
        topPanel.setBounds(0, 0, 500, 50);
        topPanel.setLayout(new BorderLayout());

        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setForeground(Color.WHITE);
        topPanel.add(heading);

        patientLabel.setBounds(10, 55, 100, 50);
        departmentLabel.setBounds(10, 100, 100, 50);
        dateLabel.setBounds(10, 150, 100, 50);
        timeLabel.setBounds(10, 200, 100, 50);
        roomLabel.setBounds(10, 250, 100, 50);

        patientInput.setBounds(120, 65, 150, 30);
        departmentInput.setBounds(120, 110, 150, 30);
        dateInput.setBounds(120, 160, 150, 30);
        timeInput.setBounds(120, 210, 150, 30);
        roomInput.setBounds(120, 260, 150, 30);

        saveButton.setBounds(10, 350, 150, 30);
        clearButton.setBounds(200, 350, 150, 30);

        saveButton.setFocusable(false);
        clearButton.setFocusable(false);

        saveButton.addActionListener(this);
        clearButton.addActionListener(this);

        window.add(topPanel);

        window.add(patientLabel);
        window.add(departmentLabel);
        window.add(dateLabel);
        window.add(timeLabel);
        window.add(roomLabel);

        window.add(patientInput);
        window.add(departmentInput);
        window.add(dateInput);
        window.add(timeInput);
        window.add(roomInput);

        window.add(saveButton);
        window.add(clearButton);

        window.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent event) {

        if (event.getSource() == saveButton) {

            String databaseURL =
                "jdbc:mysql://localhost:3306/registration";

            String sql =
                "INSERT INTO info(patient_name, department, visitdate, visittime, roomno) VALUES(?, ?, ?, ?, ?)";

            try (
                Connection con = DriverManager.getConnection(
                    databaseURL, "root", "root"
                );

                PreparedStatement prepared =
                    con.prepareStatement(sql)
            ) {

                prepared.setString(
                    1, patientInput.getText().trim()
                );

                prepared.setString(
                    2, departmentInput.getText().trim()
                );

                prepared.setDate(
                    3, Date.valueOf(dateInput.getText().trim())
                );

                prepared.setTime(
                    4, Time.valueOf(timeInput.getText().trim())
                );

                prepared.setInt(
                    5, Integer.parseInt(roomInput.getText().trim())
                );

                prepared.executeUpdate();

                JOptionPane.showMessageDialog(
                    window, "Appointment Scheduled"
                );

            } catch (Exception error) {

                JOptionPane.showMessageDialog(
                    window, "Error: " + error.getMessage()
                );
            }
        }

        if (event.getSource() == clearButton) {

            patientInput.setText("");
            departmentInput.setText("");
            dateInput.setText("");
            timeInput.setText("");
            roomInput.setText("");

            JOptionPane.showMessageDialog(
                window, "Appointment Reset"
            );
        }
    }

    public static void main(String[] args) {
        new AppointmentPreparedStatement();
    }
}
