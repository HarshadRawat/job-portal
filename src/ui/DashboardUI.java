package ui;

import dao.JobDAO;
import dao.ApplicationDAO;
import model.Job;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardUI {

    private int userId;

    public DashboardUI(int userId) {

        this.userId = userId;
        JFrame frame = new JFrame("Job Dashboard");

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🔹 SEARCH LABEL
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Search Job:"), gbc);

        // 🔹 SEARCH FIELD
        gbc.gridx = 1;
        JTextField searchField = new JTextField(20);
        panel.add(searchField, gbc);

        // 🔹 SEARCH BUTTON
        gbc.gridx = 2;
        JButton searchBtn = new JButton("Search");
        panel.add(searchBtn, gbc);

        // 🔹 JOB DISPLAY AREA
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;

        JTextArea area = new JTextArea(10, 30);
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        panel.add(scroll, gbc);

        gbc.gridwidth = 1;

        // 🔹 JOB ID LABEL
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Enter Job ID:"), gbc);

        // 🔹 JOB ID FIELD
        gbc.gridx = 1;
        JTextField jobIdField = new JTextField(10);
        panel.add(jobIdField, gbc);

        // 🔹 RESUME LABEL
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(new JLabel("Resume:"), gbc);

        // 🔹 RESUME AREA
        gbc.gridx = 1;
        gbc.gridwidth = 2;

        JTextArea resumeArea = new JTextArea(4, 20);
        panel.add(resumeArea, gbc);

        gbc.gridwidth = 1;

        // 🔹 APPLY BUTTON
        gbc.gridx = 0;
        gbc.gridy = 4;
        JButton applyBtn = new JButton("Apply");
        panel.add(applyBtn, gbc);

        // 🔹 VIEW BUTTON
        gbc.gridx = 1;
        JButton viewBtn = new JButton("View Applied Jobs");
        panel.add(viewBtn, gbc);

        frame.add(panel);

        // 🔹 FETCH JOBS
        JobDAO dao = new JobDAO();
        List<Job> jobs = dao.getAllJobs();

        // 🔹 DISPLAY JOBS
        StringBuilder sb = new StringBuilder();
        for (Job j : jobs) {
            sb.append("ID: ").append(j.getJobId()).append("\n");
            sb.append("Title: ").append(j.getTitle()).append("\n");
            sb.append("Company: ").append(j.getCompany()).append("\n");
            sb.append("Location: ").append(j.getLocation()).append("\n");
            sb.append("----------------------\n");
        }
        area.setText(sb.toString());

        // 🔹 SEARCH LOGIC
        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText();

            if (keyword.isEmpty()) {
                area.setText(sb.toString());
                return;
            }

            StringBuilder sb1 = new StringBuilder();

            for (Job j : jobs) {
                if (j.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                    sb1.append("ID: ").append(j.getJobId()).append("\n");
                    sb1.append("Title: ").append(j.getTitle()).append("\n");
                    sb1.append("Company: ").append(j.getCompany()).append("\n");
                    sb1.append("Location: ").append(j.getLocation()).append("\n");
                    sb1.append("----------------------\n");
                }
            }

            area.setText(sb1.toString());
        });

        // 🔹 APPLY LOGIC
        applyBtn.addActionListener(e -> {
            try {
                String jobIdText = jobIdField.getText();
                String resume = resumeArea.getText();

                if (jobIdText.isEmpty() || resume.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "All fields are required");
                    return;
                }

                int jobId = Integer.parseInt(jobIdText);

                ApplicationDAO dao1 = new ApplicationDAO();

                if (dao1.applyJob(userId, jobId, resume)) {
                    JOptionPane.showMessageDialog(frame, "Applied Successfully");

                    jobIdField.setText("");
                    resumeArea.setText("");

                } else {
                    JOptionPane.showMessageDialog(frame, "Failed");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Job ID");
            }
        });

        // 🔹 VIEW APPLIED JOBS
        viewBtn.addActionListener(e -> {
            ApplicationDAO dao2 = new ApplicationDAO();
            List<String> apps = dao2.getApplications(userId);;

            if (apps.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No applications found");
                return;
            }

            StringBuilder sbApps = new StringBuilder();
            for (String s : apps) {
                sbApps.append(s).append("\n");
            }

            JOptionPane.showMessageDialog(frame, sbApps.toString());
        });

        // 🔹 FRAME SETTINGS
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}