package com.mycompany.swing;



import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.text.SimpleDateFormat;

import java.util.ArrayList;

import java.util.Date;

import java.util.HashMap;

import java.util.Map;

import java.util.Random;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.swing.*;

import javax.swing.border.TitledBorder;

import javax.swing.table.DefaultTableCellRenderer;

import javax.swing.table.DefaultTableModel;

import javax.swing.table.TableRowSorter;



public class Swing extends JFrame {

    private static final String LOGIN_USERNAME = "admin";
    private static final String LOGIN_PASSWORD = "admin1234";

    private static final Color COLOR_PURE_WHITE = new Color(255, 255, 255);

    private static final Color COLOR_CARD_WHITE = new Color(255, 255, 255);

    private static final Color COLOR_BG_OVERVIEW = new Color(0xF0, 0xF7, 0xFF);     

    private static final Color COLOR_BG_PATIENT_HUB = new Color(0xE8, 0xF8, 0xF5);  

    private static final Color COLOR_BG_DOCTOR_REG = new Color(0xF3, 0xE8, 0xFF);   

    private static final Color COLOR_BG_APPOINTMENTS = new Color(0xFF, 0xF7, 0xED); 

    private static final Color COLOR_BG_STAFF = new Color(238, 242, 255);

    private static final Color COLOR_BG_BILLING = new Color(0xF0, 0xF4, 0xF8);     

    private static final Color COLOR_CARD_OVERVIEW = new Color(0xFF, 0xFF, 0xFF);

    private static final Color COLOR_CARD_PATIENT_HUB = new Color(0xF0, 0xFD, 0xFA);

    private static final Color COLOR_CARD_DOCTOR_REG = new Color(0xFA, 0xF5, 0xFF);

    private static final Color COLOR_CARD_APPOINTMENTS = new Color(0xFF, 0xFB, 0xEB);

    private static final Color COLOR_INPUT_BG = new Color(255, 255, 255);

    private static final Color COLOR_BORDER = new Color(203, 213, 225);

    private static final Color COLOR_BG_WARD_CABIN = new Color(224, 242, 241);

    private static final Color COLOR_CARD_TEAL = new Color(240, 250, 249);

    private static final Color COLOR_PRIMARY_BLUE = new Color(37, 99, 235);      

    private static final Color COLOR_VIOLET = new Color(124, 58, 237);          

    private static final Color COLOR_CYAN = new Color(13, 148, 136);            

    private static final Color COLOR_ORANGE = new Color(217, 119, 6);            

    private static final Color COLOR_SLATE = new Color(71, 85, 105);            

    private static final Color COLOR_RED = new Color(225, 29, 72);              

    private static final Color COLOR_GREEN = new Color(34, 197, 94);

    private static final Color COLOR_TEXT_DARK = new Color(30, 41, 59);



    private static final Color BILL_BLUE = new Color(37, 99, 235);

    private static final Color BILL_BLUE_LIGHT = new Color(239, 246, 255);

    private static final Color BILL_GREEN_LIGHT = new Color(240, 253, 244);

    private static final Color BILL_PURPLE = new Color(139, 92, 246);

    private static final Color BILL_PURPLE_LIGHT = new Color(250, 245, 255);

    private static final Color BILL_ORANGE_LIGHT = new Color(255, 247, 237);

    private static final Color BILL_PINK_LIGHT = new Color(253, 242, 248);

    private static final Color BILL_CYAN_LIGHT = new Color(236, 254, 255);

    private static final Color BILL_BG = new Color(245, 249, 255);



    private static final String HOSPITAL_NAME = "CarePulse Hospital";



    private final ArrayList<Patient> patientList = new ArrayList<>();

    private final ArrayList<Doctor> doctorList = new ArrayList<>();

    private final ArrayList<Appointment> appointmentList = new ArrayList<>();

    private final ArrayList<StaffMember> staffList = new ArrayList<>();

    private final Map<String, String> userAccounts = new HashMap<>();



    private final HospitalDashboardState dashboardState = new HospitalDashboardState();



    private final JComboBox<String> appPatientCombo = new JComboBox<>();

    private final JComboBox<String> appDoctorCombo = new JComboBox<>();

    private final JComboBox<String> billPatientCombo = new JComboBox<>();



    private final JLabel totalPatientsVal = new JLabel("0", SwingConstants.CENTER);

    private final JLabel totalDoctorsVal = new JLabel("0", SwingConstants.CENTER);

    private final JLabel cabinStatusVal = new JLabel("", SwingConstants.CENTER);

    private final JLabel bedStatusVal = new JLabel("", SwingConstants.CENTER);



    private DefaultTableModel patientTableModel;

    private DefaultTableModel doctorTableModel;

    private DefaultTableModel appointmentTableModel;

    private DefaultTableModel staffTableModel;

    private DefaultTableModel emergencyTableModel;

    private DefaultTableModel trackerTableModel;



    private final JLabel doctorScheduleDisplay = new JLabel("Available: Select Doctor");

    private JTabbedPane tabbedPane;

    private JTextArea noticeDisplayArea;



    private CardLayout rootCardLayout;

    private JPanel rootCardPanel;

    private JLabel loggedInUserLabel;



    public Swing() {

        setTitle(HOSPITAL_NAME + " - Modern Hospital Management System");

        setSize(1250, 920);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        Color bgStart = new Color(241, 245, 249);

        Color bgMid = new Color(224, 242, 254); 

        Color bgEnd = new Color(243, 232, 255); 



        MixedGradientPanel mainContainer = new MixedGradientPanel(bgStart, bgMid, bgEnd);

        setContentPane(mainContainer);



        staffList.add(new StaffMember("Dr. Rahman", "Senior Specialist", "Morning (8AM-4PM)", "On-Duty"));

        staffList.add(new StaffMember("Nurse Sarah", "ICU Staff Nurse", "Morning (8AM-4PM)", "On-Duty"));

        staffList.add(new StaffMember("Kalam Hossain", "Ward Assistant", "Evening (4PM-12AM)", "On-Call"));



        ensureDefaultBeds();

        updateKpiLabels();



        UIManager.put("TabbedPane.selected", COLOR_PRIMARY_BLUE);

        UIManager.put("TabbedPane.contentAreaColor", new Color(0, 0, 0, 0));

        UIManager.put("TabbedPane.focus", new Color(0, 0, 0, 0));



        rootCardLayout = new CardLayout();

        rootCardPanel = new JPanel(rootCardLayout);

        rootCardPanel.setOpaque(false);



        rootCardPanel.add(createAuthPanel(), "AUTH");

        rootCardPanel.add(createDashboardContainer(), "DASHBOARD");



        mainContainer.add(rootCardPanel, BorderLayout.CENTER);

        rootCardLayout.show(rootCardPanel, "AUTH");

    }



    private JPanel createAuthPanel() {

        JPanel outerPanel = new JPanel(new GridBagLayout());

        outerPanel.setOpaque(false);



        JPanel authCard = new JPanel(new BorderLayout(15, 15));

        authCard.setBackground(COLOR_CARD_WHITE);

        authCard.setPreferredSize(new Dimension(460, 560));

        authCard.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(COLOR_PRIMARY_BLUE, 2),

                BorderFactory.createEmptyBorder(25, 30, 25, 30)

        ));



        // Top Header with Logo & Hospital Name

        JPanel headerPanel = new JPanel();

        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        headerPanel.setOpaque(false);



        java.net.URL logoUrl = getClass().getResource("/images/hospitalpng.png");

        if (logoUrl != null) {

            ImageIcon logoIcon = new ImageIcon(logoUrl);

            Image logoImage = logoIcon.getImage().getScaledInstance(130, 65, Image.SCALE_SMOOTH);

            JLabel logoLabel = new JLabel(new ImageIcon(logoImage));

            logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            headerPanel.add(logoLabel);

            headerPanel.add(Box.createVerticalStrut(8));

        }



        JLabel titleLabel = new JLabel(HOSPITAL_NAME, SwingConstants.CENTER);

        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));

        titleLabel.setForeground(COLOR_PRIMARY_BLUE);

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        JLabel subtitleLabel = new JLabel("Welcome to " + HOSPITAL_NAME, SwingConstants.CENTER);

        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        subtitleLabel.setForeground(COLOR_SLATE);

        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        headerPanel.add(titleLabel);

        headerPanel.add(Box.createVerticalStrut(4));

        headerPanel.add(subtitleLabel);



        authCard.add(headerPanel, BorderLayout.NORTH);



        // Tabbed Auth Options: Log In & Sign In (Create Account)

        JTabbedPane authTabs = new JTabbedPane();

        authTabs.setFont(new Font("Segoe UI", Font.BOLD, 13));

        authTabs.setBackground(COLOR_CARD_WHITE);

        authTabs.setForeground(COLOR_TEXT_DARK);



        // --- LOG IN TAB ---

        JPanel loginPanel = new JPanel(new GridBagLayout());

        loginPanel.setBackground(COLOR_CARD_WHITE);

        loginPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));



        GridBagConstraints lgbc = new GridBagConstraints();

        lgbc.insets = new Insets(4, 6, 4, 6);

        lgbc.fill = GridBagConstraints.HORIZONTAL;

        lgbc.weightx = 1.0;



        JTextField loginUserField = createStyledTextField("", COLOR_PRIMARY_BLUE);

        JPasswordField loginPassField = new JPasswordField();

        loginPassField.setBackground(COLOR_INPUT_BG);

        loginPassField.setForeground(COLOR_TEXT_DARK);

        loginPassField.setCaretColor(COLOR_PRIMARY_BLUE);

        loginPassField.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        loginPassField.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(COLOR_PRIMARY_BLUE, 1),

                BorderFactory.createEmptyBorder(6, 10, 6, 10)

        ));



        char defaultLoginEcho = loginPassField.getEchoChar();

        JCheckBox showLoginPass = new JCheckBox("Show Password");

        showLoginPass.setBackground(COLOR_CARD_WHITE);

        showLoginPass.setForeground(COLOR_SLATE);

        showLoginPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        showLoginPass.setFocusPainted(false);

        showLoginPass.addActionListener(e -> {

            if (showLoginPass.isSelected()) {

                loginPassField.setEchoChar((char) 0);

            } else {

                loginPassField.setEchoChar(defaultLoginEcho);

            }

        });



        JButton loginBtn = createStyledButton("Log In", COLOR_PRIMARY_BLUE, Color.WHITE);

        loginBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));



        JLabel hintLabel = new JLabel("Please Sign Up first to create an account.", SwingConstants.CENTER);

        hintLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));

        hintLabel.setForeground(COLOR_SLATE);



        lgbc.gridx = 0; lgbc.gridy = 0; loginPanel.add(createStyledLabel("Username:"), lgbc);

        lgbc.gridy = 1; loginPanel.add(loginUserField, lgbc);

        lgbc.gridy = 2; loginPanel.add(createStyledLabel("Password:"), lgbc);

        lgbc.gridy = 3; loginPanel.add(loginPassField, lgbc);

        lgbc.gridy = 4; lgbc.insets = new Insets(2, 4, 2, 4); loginPanel.add(showLoginPass, lgbc);

        lgbc.gridy = 5; lgbc.insets = new Insets(12, 4, 6, 4); loginPanel.add(loginBtn, lgbc);

        lgbc.gridy = 6; lgbc.insets = new Insets(4, 4, 4, 4); loginPanel.add(hintLabel, lgbc);



        // --- SIGN IN / SIGN UP TAB ---

        JPanel signUpPanel = new JPanel(new GridBagLayout());

        signUpPanel.setBackground(COLOR_CARD_WHITE);

        signUpPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));



        GridBagConstraints sgbc = new GridBagConstraints();

        sgbc.insets = new Insets(5, 4, 5, 4);

        sgbc.fill = GridBagConstraints.HORIZONTAL;

        sgbc.weightx = 1.0;



        JTextField regUserField = createStyledTextField("", COLOR_CYAN);

        JPasswordField regPassField = new JPasswordField();

        regPassField.setBackground(COLOR_INPUT_BG);

        regPassField.setForeground(COLOR_TEXT_DARK);

        regPassField.setCaretColor(COLOR_CYAN);

        regPassField.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        regPassField.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(COLOR_CYAN, 1),

                BorderFactory.createEmptyBorder(6, 10, 6, 10)

        ));



        JPasswordField regConfirmPassField = new JPasswordField();

        regConfirmPassField.setBackground(COLOR_INPUT_BG);

        regConfirmPassField.setForeground(COLOR_TEXT_DARK);

        regConfirmPassField.setCaretColor(COLOR_CYAN);

        regConfirmPassField.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        regConfirmPassField.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(COLOR_CYAN, 1),

                BorderFactory.createEmptyBorder(6, 10, 6, 10)

        ));



        char defaultRegEcho = regPassField.getEchoChar();

        char defaultConfirmEcho = regConfirmPassField.getEchoChar();

        JCheckBox showRegPass = new JCheckBox("Show Password");

        showRegPass.setBackground(COLOR_CARD_WHITE);

        showRegPass.setForeground(COLOR_SLATE);

        showRegPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        showRegPass.setFocusPainted(false);

        showRegPass.addActionListener(e -> {

            if (showRegPass.isSelected()) {

                regPassField.setEchoChar((char) 0);

                regConfirmPassField.setEchoChar((char) 0);

            } else {

                regPassField.setEchoChar(defaultRegEcho);

                regConfirmPassField.setEchoChar(defaultConfirmEcho);

            }

        });



        JButton signUpBtn = createStyledButton("Sign Up & Create Account", COLOR_CYAN, Color.WHITE);

        signUpBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));



        sgbc.gridx = 0; sgbc.gridy = 0; signUpPanel.add(createStyledLabel("New Username:"), sgbc);

        sgbc.gridy = 1; signUpPanel.add(regUserField, sgbc);

        sgbc.gridy = 2; signUpPanel.add(createStyledLabel("Password:"), sgbc);

        sgbc.gridy = 3; signUpPanel.add(regPassField, sgbc);

        sgbc.gridy = 4; signUpPanel.add(createStyledLabel("Confirm Password:"), sgbc);

        sgbc.gridy = 5; signUpPanel.add(regConfirmPassField, sgbc);

        sgbc.gridy = 6; sgbc.insets = new Insets(2, 4, 2, 4); signUpPanel.add(showRegPass, sgbc);

        sgbc.gridy = 7; sgbc.insets = new Insets(10, 4, 4, 4); signUpPanel.add(signUpBtn, sgbc);



        authTabs.addTab(" Log In ", loginPanel);

        authTabs.addTab(" Sign Up ", signUpPanel);



        authCard.add(authTabs, BorderLayout.CENTER);

        outerPanel.add(authCard);



        loginBtn.addActionListener(e -> {

            String username = loginUserField.getText().trim();

            String password = new String(loginPassField.getPassword());



            if (username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please enter both username and password!", "Login Error", JOptionPane.WARNING_MESSAGE);

                return;

            }



            if (userAccounts.isEmpty()) {

                JOptionPane.showMessageDialog(this, "No accounts registered yet. Please Sign Up first!", "Login Failed", JOptionPane.WARNING_MESSAGE);

                return;

            }



            if (userAccounts.containsKey(username) && userAccounts.get(username).equals(password)) {

                loggedInUserLabel.setText(HOSPITAL_NAME + "  |  Signed in as: " + username);

                loginPassField.setText("");

                rootCardLayout.show(rootCardPanel, "DASHBOARD");

            } else {

                JOptionPane.showMessageDialog(this, "Invalid username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);

            }

        });



        signUpBtn.addActionListener(e -> {

            String newUser = regUserField.getText().trim();

            String newPass = new String(regPassField.getPassword());

            String confirmPass = new String(regConfirmPassField.getPassword());



            if (newUser.isEmpty() || newPass.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Sign Up Error", JOptionPane.WARNING_MESSAGE);

                return;

            }

            if (!newPass.equals(confirmPass)) {

                JOptionPane.showMessageDialog(this, "Passwords do not match!", "Sign Up Error", JOptionPane.ERROR_MESSAGE);

                return;

            }

            if (userAccounts.containsKey(newUser)) {

                JOptionPane.showMessageDialog(this, "Username already exists! Please choose another.", "Sign Up Error", JOptionPane.ERROR_MESSAGE);

                return;

            }



            userAccounts.put(newUser, newPass);

            JOptionPane.showMessageDialog(this, "Account created successfully! You can now Log In.");

            regUserField.setText("");

            regPassField.setText("");

            regConfirmPassField.setText("");

            loginUserField.setText(newUser);

            authTabs.setSelectedIndex(0);

        });



        return outerPanel;

    }



    private JPanel createDashboardContainer() {

        JPanel dashboardContainer = new JPanel(new BorderLayout());

        dashboardContainer.setOpaque(false);



        JPanel topBar = new JPanel(new BorderLayout());

        topBar.setBackground(COLOR_PURE_WHITE);

        topBar.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createMatteBorder(0, 0, 1, 0, COLOR_BORDER),

                BorderFactory.createEmptyBorder(8, 16, 8, 16)

        ));



        loggedInUserLabel = new JLabel(HOSPITAL_NAME);

        loggedInUserLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        loggedInUserLabel.setForeground(COLOR_PRIMARY_BLUE);



        JButton logoutBtn = createStyledButton("Log Out", COLOR_RED, Color.WHITE);

        logoutBtn.addActionListener(e -> rootCardLayout.show(rootCardPanel, "AUTH"));



        topBar.add(loggedInUserLabel, BorderLayout.WEST);

        topBar.add(logoutBtn, BorderLayout.EAST);



        tabbedPane = new JTabbedPane();

        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));

        tabbedPane.setBackground(COLOR_PURE_WHITE);

        tabbedPane.setForeground(COLOR_TEXT_DARK);



        tabbedPane.addTab(" Dashboard Overview ", createOverviewPanel());

        tabbedPane.addTab(" Patient Registration & Directory ", createCombinedPatientPanel());

        tabbedPane.addTab(" Register Doctor & Directory ", createDoctorRegistrationPanel());

        tabbedPane.addTab(" Appointments & Queue ", createAppointmentPanel());

        tabbedPane.addTab(" Staff & Shift Roster ", createStaffShiftPanel());

        tabbedPane.addTab(" Ward & Cabin Tracker ", createTrackerPanel());

        tabbedPane.addTab(" Billing Terminal ", createBillingPanel());



        dashboardContainer.add(topBar, BorderLayout.NORTH);

        dashboardContainer.add(tabbedPane, BorderLayout.CENTER);



        return dashboardContainer;

    }



    private void ensureDefaultBeds() {

        String[][] defaults = {

            {"C-101", "Cabin", "VIP Single", "true", "true", "true"},

            {"C-102", "Cabin", "Deluxe AC", "false", "true", "true"},

            {"C-103", "Cabin", "Double AC", "false", "true", "true"},

            {"C-104", "Cabin", "Non-AC Cabin", "false", "false", "true"},

            {"W-201", "Ward", "Male Ward", "false", "true", "true"},

            {"W-202", "Ward", "Female Ward", "false", "true", "true"},

            {"W-203", "Ward", "Pediatric (Child) Ward", "false", "true", "true"},

            {"W-204", "Ward", "Isolation Ward", "true", "true", "true"}

        };

        for (String[] def : defaults) {

            boolean exists = false;

            for (Bed b : dashboardState.getBedList()) {

                if (def[2].equalsIgnoreCase(b.getSubCategory())) {

                    exists = true;

                    break;

                }

            }

            if (!exists) {

                dashboardState.getBedList().add(new Bed(

                    def[0], def[1], def[2],

                    Boolean.parseBoolean(def[3]),

                    Boolean.parseBoolean(def[4]),

                    Boolean.parseBoolean(def[5])

                ));

            }

        }

    }



    private void updateKpiLabels() {

        cabinStatusVal.setText("Booked: " + dashboardState.getOccupiedCabins() + " | Avail: " + dashboardState.getAvailableCabins());

        bedStatusVal.setText("Booked: " + dashboardState.getOccupiedBeds() + " | Avail: " + dashboardState.getAvailableBeds());

    }



    private void alignTableCenter(JTable table) {

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

        }



        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer();

        headerRenderer.setHorizontalAlignment(JLabel.CENTER);

    }



    private JButton createStyledButton(String text, Color bgColor, Color fgColor) {

        JButton btn = new JButton(text) {

            @Override

            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                

                if (getModel().isRollover()) {

                    g2.setColor(bgColor.darker());

                } else {

                    g2.setColor(bgColor);

                }

                

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

                

                super.paintComponent(g);

                g2.dispose();

            }

        };

        

        btn.setContentAreaFilled(false);

        btn.setOpaque(false);

        btn.setForeground(fgColor);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btn.setFocusPainted(false);

        btn.setBorderPainted(false);

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        

        return btn;

    }



    private JTextField createStyledTextField(String defaultText, Color accentColor) {

        JTextField field = new JTextField(defaultText);

        field.setBackground(COLOR_INPUT_BG);

        field.setForeground(COLOR_TEXT_DARK);

        field.setCaretColor(accentColor);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        field.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(accentColor, 1),

                BorderFactory.createEmptyBorder(6, 10, 6, 10)

        ));

        return field;

    }



    private <T> JComboBox<T> createStyledComboBox(JComboBox<T> combo) {

        combo.setBackground(COLOR_INPUT_BG);

        combo.setForeground(COLOR_TEXT_DARK);

        combo.setFont(new Font("Segoe UI", Font.BOLD, 12));

        return combo;

    }



    private TitledBorder createCustomTitledBorder(String title, Color accentColor) {

        return BorderFactory.createTitledBorder(

                BorderFactory.createLineBorder(accentColor, 1),

                " " + title + " ",

                TitledBorder.LEFT,

                TitledBorder.TOP,

                new Font("Segoe UI", Font.BOLD, 14),

                accentColor

        );

    }



    private JLabel createStyledLabel(String text) {

        JLabel label = new JLabel(text);

        label.setForeground(COLOR_TEXT_DARK);

        label.setFont(new Font("Segoe UI", Font.BOLD, 12));

        return label;

    }



    private JPanel createOverviewPanel() {

        JPanel panel = new JPanel(new BorderLayout(12, 12));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_OVERVIEW);

        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));



        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 12, 12));

        cardsPanel.setOpaque(false);

        cardsPanel.add(new KpiCardPanel("Registered Patients", totalPatientsVal, COLOR_CYAN, COLOR_CARD_OVERVIEW));

        cardsPanel.add(new KpiCardPanel("Registered Doctors", totalDoctorsVal, COLOR_VIOLET, COLOR_CARD_OVERVIEW));

        cardsPanel.add(new KpiCardPanel("Cabin Availability", cabinStatusVal, COLOR_SLATE, COLOR_CARD_OVERVIEW));

        cardsPanel.add(new KpiCardPanel("Ward Bed Availability", bedStatusVal, COLOR_PRIMARY_BLUE, COLOR_CARD_OVERVIEW));



        panel.add(cardsPanel, BorderLayout.NORTH);



        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 12, 12));

        centerGrid.setOpaque(false);



        // --- NOTICE BOARD CARD ---

        JPanel noticeBoardCard = new JPanel(new BorderLayout(10, 10));

        noticeBoardCard.setBackground(COLOR_CARD_OVERVIEW);

        noticeBoardCard.setBorder(createCustomTitledBorder("Hospital Notice Board & Broadcast", COLOR_ORANGE));



        noticeDisplayArea = new JTextArea();

        noticeDisplayArea.setEditable(false);

        noticeDisplayArea.setLineWrap(true);

        noticeDisplayArea.setWrapStyleWord(true);

        noticeDisplayArea.setFont(new Font("Segoe UI", Font.BOLD, 13));

        noticeDisplayArea.setForeground(new Color(180, 83, 9)); 

        noticeDisplayArea.setBackground(new Color(254, 243, 199)); 

        noticeDisplayArea.setText("[NOTICE] All doctors are requested to attend the clinical review meeting today at 4:00 PM.\n\n[GENERAL] Visitors are strictly advised to follow visiting hours from 04:00 PM to 07:00 PM.\n\n[EMERGENCY] Code Blue response protocol updated. Please check staff manual.");

        noticeDisplayArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));



        JScrollPane noticeScroll = new JScrollPane(noticeDisplayArea);

        noticeScroll.setBorder(BorderFactory.createLineBorder(COLOR_ORANGE, 1));



        JPanel noticeInputPanel = new JPanel(new BorderLayout(6, 6));

        noticeInputPanel.setOpaque(false);

        JTextField noticeInputField = createStyledTextField("Type new official notice...", COLOR_ORANGE);

        JButton postNoticeBtn = createStyledButton("Post Notice", COLOR_ORANGE, Color.WHITE);



        noticeInputPanel.add(noticeInputField, BorderLayout.CENTER);

        noticeInputPanel.add(postNoticeBtn, BorderLayout.EAST);



        noticeBoardCard.add(noticeScroll, BorderLayout.CENTER);

        noticeBoardCard.add(noticeInputPanel, BorderLayout.SOUTH);



        JPanel rightColumn = new JPanel(new BorderLayout(10, 10));

        rightColumn.setOpaque(false);



        // --- HOSPITAL WELCOME CARD (Replaced Quick Actions) ---

        JPanel welcomeCard = new JPanel(new BorderLayout(8, 8));

        welcomeCard.setBackground(COLOR_CARD_OVERVIEW);

        welcomeCard.setBorder(createCustomTitledBorder(HOSPITAL_NAME, COLOR_CYAN));



        JPanel welcomeContent = new JPanel();

        welcomeContent.setLayout(new BoxLayout(welcomeContent, BoxLayout.Y_AXIS));

        welcomeContent.setOpaque(false);

        welcomeContent.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));



        java.net.URL overviewLogoUrl = getClass().getResource("/images/hospitalpng.png");

        if (overviewLogoUrl != null) {

            ImageIcon logoIcon = new ImageIcon(overviewLogoUrl);

            Image logoImage = logoIcon.getImage().getScaledInstance(140, 70, Image.SCALE_SMOOTH);

            JLabel overviewLogoLabel = new JLabel(new ImageIcon(logoImage));

            overviewLogoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            welcomeContent.add(overviewLogoLabel);

            welcomeContent.add(Box.createVerticalStrut(12));

        }



        JLabel hospitalNameLabel = new JLabel(HOSPITAL_NAME, SwingConstants.CENTER);

        hospitalNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));

        hospitalNameLabel.setForeground(COLOR_PRIMARY_BLUE);

        hospitalNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        JLabel welcomeMessageLabel = new JLabel("Welcome to " + HOSPITAL_NAME, SwingConstants.CENTER);

        welcomeMessageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        welcomeMessageLabel.setForeground(COLOR_CYAN);

        welcomeMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        welcomeContent.add(hospitalNameLabel);

        welcomeContent.add(Box.createVerticalStrut(8));

        welcomeContent.add(welcomeMessageLabel);



        welcomeCard.add(welcomeContent, BorderLayout.CENTER);



        JPanel emergencyCard = new JPanel(new BorderLayout(6, 6));

        emergencyCard.setBackground(COLOR_CARD_OVERVIEW);

        emergencyCard.setBorder(createCustomTitledBorder("Emergency Bed Requests & Priority Queue", COLOR_RED));



        String[] emCols = {"Patient Name", "Required Type", "Priority Level", "Status"};

        emergencyTableModel = new DefaultTableModel(emCols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) { return false; }

        };



        emergencyTableModel.addRow(new Object[]{"Sultana Begum", "Isolation Ward", "HIGH (Critical)", "Pending"});

        emergencyTableModel.addRow(new Object[]{"Kamal Uddin", "VIP Single Cabin", "MEDIUM", "Pending"});



        JTable emergencyTable = new JTable(emergencyTableModel);

        emergencyTable.setBackground(COLOR_CARD_WHITE);

        emergencyTable.setForeground(COLOR_TEXT_DARK);

        emergencyTable.setGridColor(COLOR_BORDER);

        emergencyTable.setRowHeight(24);

        emergencyTable.setFont(new Font("Segoe UI", Font.PLAIN, 11));



        emergencyTable.getTableHeader().setBackground(COLOR_RED);

        emergencyTable.getTableHeader().setForeground(Color.WHITE);

        emergencyTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));



        // Center Align for Emergency Table

        alignTableCenter(emergencyTable);



        emergencyTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {

            @Override

            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                l.setHorizontalAlignment(SwingConstants.CENTER);

                l.setFont(new Font("Segoe UI", Font.BOLD, 11));



                String val = String.valueOf(value);

                if (val.contains("HIGH") || val.contains("Critical")) {

                    l.setForeground(COLOR_RED);

                } else if (val.contains("MEDIUM")) {

                    l.setForeground(COLOR_ORANGE);

                } else {

                    l.setForeground(COLOR_CYAN);

                }

                return l;

            }

        });



        JScrollPane emScroll = new JScrollPane(emergencyTable);

        emScroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));



        JPanel emControlBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 2));

        emControlBar.setOpaque(false);



        JButton addEmRequestBtn = createStyledButton("Add Request", COLOR_RED, Color.WHITE);

        JButton resolveEmBtn = createStyledButton("Allocate & Clear", COLOR_GREEN, Color.WHITE);



        emControlBar.add(addEmRequestBtn);

        emControlBar.add(resolveEmBtn);



        emergencyCard.add(emScroll, BorderLayout.CENTER);

        emergencyCard.add(emControlBar, BorderLayout.SOUTH);



        rightColumn.add(welcomeCard, BorderLayout.NORTH);

        rightColumn.add(emergencyCard, BorderLayout.CENTER);



        centerGrid.add(rightColumn);

        centerGrid.add(noticeBoardCard);



        panel.add(centerGrid, BorderLayout.CENTER);



        postNoticeBtn.addActionListener(e -> {

            String newNotice = noticeInputField.getText().trim();

            if (!newNotice.isEmpty() && !newNotice.equals("Type new official notice...")) {

                String timeStamp = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());

                noticeDisplayArea.setText("[" + timeStamp + "] " + newNotice + "\n\n" + noticeDisplayArea.getText());

                JOptionPane.showMessageDialog(this, "Notice Posted Successfully!");

                noticeInputField.setText("");

            } else {

                JOptionPane.showMessageDialog(this, "Please enter a valid notice!");

            }

        });



        addEmRequestBtn.addActionListener(e -> {

            JTextField pNameField = new JTextField();

            JComboBox<String> bedTypeCombo = new JComboBox<>(new String[]{"VIP Single", "Deluxe AC", "Male Ward", "Female Ward", "Pediatric Ward", "Isolation Ward"});

            JComboBox<String> priorityCombo = new JComboBox<>(new String[]{"HIGH (Critical)", "MEDIUM", "LOW"});



            Object[] message = {

                "Patient Name:", pNameField,

                "Bed / Sub-Category Type:", bedTypeCombo,

                "Priority Level:", priorityCombo

            };



            int option = JOptionPane.showConfirmDialog(this, message, "New Emergency Bed Request", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION && !pNameField.getText().trim().isEmpty()) {

                emergencyTableModel.addRow(new Object[]{

                    pNameField.getText().trim(),

                    bedTypeCombo.getSelectedItem(),

                    priorityCombo.getSelectedItem(),

                    "Pending"

                });

                JOptionPane.showMessageDialog(this, "Emergency Request Added to Priority Queue!");

            }

        });



        resolveEmBtn.addActionListener(e -> {

            int selectedRow = emergencyTable.getSelectedRow();

            if (selectedRow >= 0) {

                emergencyTableModel.removeRow(selectedRow);

                JOptionPane.showMessageDialog(this, "Emergency Request Allocated & Cleared!");

            } else {

                JOptionPane.showMessageDialog(this, "Please select an emergency request row from the list!");

            }

        });



        return panel;

    }



    private JPanel createCombinedPatientPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_PATIENT_HUB);

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel regFormCard = new JPanel(new GridBagLayout());

        regFormCard.setBackground(COLOR_CARD_PATIENT_HUB);

        regFormCard.setBorder(createCustomTitledBorder("Register New Patient", COLOR_CYAN));

        regFormCard.setPreferredSize(new Dimension(380, 0));



        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;



        JTextField pName = createStyledTextField("", COLOR_CYAN);

        JTextField pAge = createStyledTextField("", COLOR_CYAN);

        JTextField pDisease = createStyledTextField("", COLOR_CYAN);

        JButton pBtn = createStyledButton("Add Patient", COLOR_CYAN, Color.WHITE);



        gbc.gridx = 0; gbc.gridy = 0; regFormCard.add(createStyledLabel("Patient Name:"), gbc);

        gbc.gridx = 0; gbc.gridy = 1; regFormCard.add(pName, gbc);



        gbc.gridx = 0; gbc.gridy = 2; regFormCard.add(createStyledLabel("Age:"), gbc);

        gbc.gridx = 0; gbc.gridy = 3; regFormCard.add(pAge, gbc);



        gbc.gridx = 0; gbc.gridy = 4; regFormCard.add(createStyledLabel("Disease / Diagnosis:"), gbc);

        gbc.gridx = 0; gbc.gridy = 5; regFormCard.add(pDisease, gbc);



        gbc.gridx = 0; gbc.gridy = 6; gbc.insets = new Insets(20, 8, 8, 8);

        regFormCard.add(pBtn, gbc);



        JPanel dirCard = new JPanel(new BorderLayout(10, 10));

        dirCard.setBackground(COLOR_CARD_PATIENT_HUB);

        dirCard.setBorder(createCustomTitledBorder("Patient Directory & Records", COLOR_CYAN));



        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        searchPanel.setOpaque(false);



        JTextField searchField = createStyledTextField("", COLOR_CYAN);

        searchField.setPreferredSize(new Dimension(250, 32));

        JLabel searchLabel = createStyledLabel("Search Patient:");



        searchPanel.add(searchLabel);

        searchPanel.add(searchField);



        String[] cols = {"Name", "Age", "Disease / Diagnosis"};

        patientTableModel = new DefaultTableModel(cols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) { return false; }

        };



        JTable table = new JTable(patientTableModel);

        table.setBackground(COLOR_CARD_WHITE);

        table.setForeground(COLOR_TEXT_DARK);

        table.setGridColor(COLOR_BORDER);

        table.setRowHeight(30);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));



        table.getTableHeader().setBackground(COLOR_CYAN);

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));



        // Center Align for Patient Directory Table

        alignTableCenter(table);



        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(patientTableModel);

        table.setRowSorter(sorter);



        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {

            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }

            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }

            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }



            private void filter() {

                String text = searchField.getText().trim();

                if (text.length() == 0) {

                    sorter.setRowFilter(null);

                } else {

                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));

                }

            }

        });



        JScrollPane pane = new JScrollPane(table);

        pane.getViewport().setBackground(COLOR_CARD_WHITE);

        pane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));



        JPanel patientActionBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        patientActionBar.setOpaque(false);

        JButton editPatientBtn = createStyledButton("Edit Patient", COLOR_PRIMARY_BLUE, Color.WHITE);

        JButton deletePatientBtn = createStyledButton("Delete Patient", COLOR_RED, Color.WHITE);

        patientActionBar.add(editPatientBtn);

        patientActionBar.add(deletePatientBtn);



        dirCard.add(searchPanel, BorderLayout.NORTH);

        dirCard.add(pane, BorderLayout.CENTER);

        dirCard.add(patientActionBar, BorderLayout.SOUTH);



        panel.add(regFormCard, BorderLayout.WEST);

        panel.add(dirCard, BorderLayout.CENTER);



        editPatientBtn.addActionListener(e -> {

            int selRow = table.getSelectedRow();

            if (selRow < 0) {

                JOptionPane.showMessageDialog(this, "Please select a patient from the table first!");

                return;

            }

            int modelRow = table.convertRowIndexToModel(selRow);

            Patient oldP = patientList.get(modelRow);



            JTextField editName = new JTextField(oldP.getName());

            JTextField editAge = new JTextField(String.valueOf(oldP.getAge()));

            JTextField editDisease = new JTextField(oldP.getDisease());



            Object[] fields = {

                "Patient Name:", editName,

                "Age:", editAge,

                "Disease / Diagnosis:", editDisease

            };



            int option = JOptionPane.showConfirmDialog(this, fields, "Edit Patient Details", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {

                try {

                    String newName = editName.getText().trim();

                    int newAge = Integer.parseInt(editAge.getText().trim());

                    String newDisease = editDisease.getText().trim();

                    if (newName.isEmpty()) {

                        JOptionPane.showMessageDialog(this, "Please enter patient name!");

                        return;

                    }

                    Patient updated = new Patient(newName, newAge, newDisease);

                    patientList.set(modelRow, updated);

                    patientTableModel.setValueAt(newName, modelRow, 0);

                    patientTableModel.setValueAt(newAge, modelRow, 1);

                    patientTableModel.setValueAt(newDisease, modelRow, 2);



                    appPatientCombo.removeItemAt(modelRow);

                    appPatientCombo.insertItemAt(newName, modelRow);

                    billPatientCombo.removeItemAt(modelRow);

                    billPatientCombo.insertItemAt(newName, modelRow);



                    JOptionPane.showMessageDialog(this, "Patient Updated Successfully!");

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(this, "Please enter a valid numerical age!");

                }

            }

        });



        deletePatientBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selRow = table.getSelectedRow();
                if (selRow < 0) {
                    JOptionPane.showMessageDialog(Swing.this, "Please select a patient from the table first!");
                    return;
                }
                int modelRow = table.convertRowIndexToModel(selRow);
                String targetName = patientList.get(modelRow).getName();
                int confirm = JOptionPane.showConfirmDialog(Swing.this, "Delete patient ");
                int YES_NO_OPTION = JOptionPane.YES_NO_OPTION;
                        
                        if (confirm == JOptionPane.YES_OPTION) {
                            patientList.remove(modelRow);
                            patientTableModel.removeRow(modelRow);
                            appPatientCombo.removeItemAt(modelRow);
                            billPatientCombo.removeItemAt(modelRow);
                            totalPatientsVal.setText(String.valueOf(patientList.size()));
                            JOptionPane.showMessageDialog(Swing.this, "Patient Deleted Successfully!");
                }
            }
        });



        pBtn.addActionListener(e -> {

            try {

                String name = pName.getText().trim();

                int age = Integer.parseInt(pAge.getText().trim());

                String disease = pDisease.getText().trim();



                if (!name.isEmpty()) {

                    Patient p = new Patient(name, age, disease);

                    patientList.add(p);

                    appPatientCombo.addItem(p.getName());

                    billPatientCombo.addItem(p.getName());



                    patientTableModel.addRow(new Object[]{p.getName(), p.getAge(), p.getDisease()});

                    totalPatientsVal.setText(String.valueOf(patientList.size()));



                    JOptionPane.showMessageDialog(this, "Patient Registered Successfully!");

                    pName.setText(""); pAge.setText(""); pDisease.setText("");

                } else {

                    JOptionPane.showMessageDialog(this, "Please enter patient name!");

                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this, "Please enter a valid numerical age!");

            }

        });



        return panel;

    }



    private JPanel createDoctorRegistrationPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_DOCTOR_REG);

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel formCard = new JPanel(new GridBagLayout());

        formCard.setBackground(COLOR_CARD_DOCTOR_REG);

        formCard.setBorder(createCustomTitledBorder("Register New Doctor & Schedule", COLOR_VIOLET));

        formCard.setPreferredSize(new Dimension(380, 0));



        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;



        JTextField dName = createStyledTextField("", COLOR_VIOLET);

        JTextField dSpec = createStyledTextField("", COLOR_VIOLET);

        JTextField dTime = createStyledTextField("10:00 AM - 04:00 PM", COLOR_VIOLET);

        JButton dBtn = createStyledButton("Add Doctor", COLOR_VIOLET, Color.WHITE);



        gbc.gridx = 0; gbc.gridy = 0; formCard.add(createStyledLabel("Doctor Name:"), gbc);

        gbc.gridx = 0; gbc.gridy = 1; formCard.add(dName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; formCard.add(createStyledLabel("Specialty:"), gbc);

        gbc.gridx = 0; gbc.gridy = 3; formCard.add(dSpec, gbc);

        gbc.gridx = 0; gbc.gridy = 4; formCard.add(createStyledLabel("Available Hours:"), gbc);

        gbc.gridx = 0; gbc.gridy = 5; formCard.add(dTime, gbc);

        gbc.gridx = 0; gbc.gridy = 6; gbc.insets = new Insets(20, 10, 10, 10); formCard.add(dBtn, gbc);



        JPanel dirCard = new JPanel(new BorderLayout(10, 10));

        dirCard.setBackground(COLOR_CARD_DOCTOR_REG);

        dirCard.setBorder(createCustomTitledBorder("Doctor Directory & Records", COLOR_VIOLET));



        String[] cols = {"Doctor Name", "Specialty", "Available Time"};

        doctorTableModel = new DefaultTableModel(cols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) { return false; }

        };



        JTable table = new JTable(doctorTableModel);

        table.setBackground(COLOR_CARD_WHITE);

        table.setForeground(COLOR_TEXT_DARK);

        table.setGridColor(COLOR_BORDER);

        table.setRowHeight(30);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));



        table.getTableHeader().setBackground(COLOR_VIOLET);

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));



        // Center Align for Doctor Table

        alignTableCenter(table);



        JScrollPane pane = new JScrollPane(table);

        pane.getViewport().setBackground(COLOR_CARD_WHITE);

        pane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));



        JPanel doctorActionBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        doctorActionBar.setOpaque(false);

        JButton editDoctorBtn = createStyledButton("Edit Doctor", COLOR_PRIMARY_BLUE, Color.WHITE);

        JButton deleteDoctorBtn = createStyledButton("Delete Doctor", COLOR_RED, Color.WHITE);

        doctorActionBar.add(editDoctorBtn);

        doctorActionBar.add(deleteDoctorBtn);



        dirCard.add(pane, BorderLayout.CENTER);

        dirCard.add(doctorActionBar, BorderLayout.SOUTH);



        panel.add(formCard, BorderLayout.WEST);

        panel.add(dirCard, BorderLayout.CENTER);



        editDoctorBtn.addActionListener(e -> {

            int selRow = table.getSelectedRow();

            if (selRow < 0) {

                JOptionPane.showMessageDialog(this, "Please select a doctor from the table first!");

                return;

            }

            String oldName = String.valueOf(doctorTableModel.getValueAt(selRow, 0));

            String oldSpec = String.valueOf(doctorTableModel.getValueAt(selRow, 1));

            String oldTime = String.valueOf(doctorTableModel.getValueAt(selRow, 2));



            JTextField editName = new JTextField(oldName);

            JTextField editSpec = new JTextField(oldSpec);

            JTextField editTime = new JTextField(oldTime);



            Object[] fields = {

                "Doctor Name:", editName,

                "Specialty:", editSpec,

                "Available Hours:", editTime

            };



            int option = JOptionPane.showConfirmDialog(this, fields, "Edit Doctor Details", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {

                String newName = editName.getText().trim();

                String newSpec = editSpec.getText().trim();

                String newTime = editTime.getText().trim();

                if (newName.isEmpty() || newTime.isEmpty()) {

                    JOptionPane.showMessageDialog(this, "Please enter doctor name and available time!");

                    return;

                }

                Doctor updated = new Doctor(newName, newSpec, newTime);

                doctorList.set(selRow, updated);

                doctorTableModel.setValueAt(newName, selRow, 0);

                doctorTableModel.setValueAt(newSpec, selRow, 1);

                doctorTableModel.setValueAt(newTime, selRow, 2);



                appDoctorCombo.removeItemAt(selRow);

                appDoctorCombo.insertItemAt(newName, selRow);

                if (appDoctorCombo.getSelectedIndex() == selRow) {

                    doctorScheduleDisplay.setText(newTime);

                }



                JOptionPane.showMessageDialog(this, "Doctor Updated Successfully!");

            }

        });



        deleteDoctorBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selRow = table.getSelectedRow();
                if (selRow < 0) {
                    JOptionPane.showMessageDialog(Swing.this, "Please select a doctor from the table first!");
                    return;
                }
                String targetName = String.valueOf(doctorTableModel.getValueAt(selRow, 0));
                int confirm = JOptionPane.showConfirmDialog(Swing.this, "Delete doctor ");
                int YES_NO_OPTION = JOptionPane.YES_NO_OPTION;
                if (confirm == JOptionPane.YES_OPTION) {
                    doctorList.remove(selRow);
                    doctorTableModel.removeRow(selRow);
                    appDoctorCombo.removeItemAt(selRow);
                    totalDoctorsVal.setText(String.valueOf(doctorList.size()));
                    if (doctorList.isEmpty()) {
                        
                        doctorScheduleDisplay.setText("Available: Select Doctor");
                        
                    }   JOptionPane.showMessageDialog(Swing.this, "Doctor Deleted Successfully!");
                }
            }
        });



        dBtn.addActionListener(e -> {

            String name = dName.getText().trim();

            String spec = dSpec.getText().trim();

            String time = dTime.getText().trim();



            if (!name.isEmpty() && !time.isEmpty()) {

                Doctor d = new Doctor(name, spec, time);

                doctorList.add(d);

                appDoctorCombo.addItem(d.getName());

                

                doctorTableModel.addRow(new Object[]{name, spec, time});



                totalDoctorsVal.setText(String.valueOf(doctorList.size()));



                JOptionPane.showMessageDialog(this, "Doctor Registered Successfully!");

                dName.setText(""); dSpec.setText(""); dTime.setText("10:00 AM - 04:00 PM");

            } else {

                JOptionPane.showMessageDialog(this, "Please enter doctor name and available time!");

            }

        });



        return panel;

    }



    private JPanel createAppointmentPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_APPOINTMENTS);

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));

        form.setBackground(COLOR_CARD_APPOINTMENTS);

        form.setBorder(createCustomTitledBorder("Schedule New Appointment", COLOR_ORANGE));



        JTextField dateField = createStyledTextField("2026-07-26", COLOR_ORANGE);

        JTextField timeField = createStyledTextField("10:30 AM", COLOR_ORANGE);

        JButton bookBtn = createStyledButton("Book Appointment", COLOR_ORANGE, Color.WHITE);



        doctorScheduleDisplay.setFont(new Font("Segoe UI", Font.BOLD, 12));

        doctorScheduleDisplay.setForeground(COLOR_ORANGE);



        form.add(createStyledLabel("Select Patient:")); form.add(createStyledComboBox(appPatientCombo));

        form.add(createStyledLabel("Select Doctor:")); form.add(createStyledComboBox(appDoctorCombo));

        form.add(createStyledLabel("Doctor Hours:")); form.add(doctorScheduleDisplay);

        form.add(createStyledLabel("Date:")); form.add(dateField);

        form.add(createStyledLabel("Time Slot:")); form.add(timeField);

        form.add(new JLabel("")); form.add(bookBtn);



        appDoctorCombo.addActionListener(e -> {

            int selIdx = appDoctorCombo.getSelectedIndex();

            if (selIdx >= 0 && selIdx < doctorList.size()) {

                doctorScheduleDisplay.setText(doctorList.get(selIdx).getAvailableTime());

            }

        });



        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));

        tablePanel.setBackground(COLOR_CARD_APPOINTMENTS);

        tablePanel.setBorder(createCustomTitledBorder("Live Patient Queue & Appointment Status", COLOR_ORANGE));



        String[] cols = {"Patient Name", "Assigned Doctor", "Date", "Time", "Queue Status"};

        appointmentTableModel = new DefaultTableModel(cols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) { return false; }

        };



        JTable table = new JTable(appointmentTableModel);

        table.setBackground(COLOR_CARD_WHITE);

        table.setForeground(COLOR_TEXT_DARK);

        table.setGridColor(COLOR_BORDER);

        table.setRowHeight(32);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));



        table.getTableHeader().setBackground(COLOR_ORANGE);

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));



        // Center Align for Appointment Table

        alignTableCenter(table);



        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {

            @Override

            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                l.setHorizontalAlignment(SwingConstants.CENTER);

                l.setFont(new Font("Segoe UI", Font.BOLD, 12));



                String val = String.valueOf(value);

                if ("Waiting".equalsIgnoreCase(val)) {

                    l.setForeground(COLOR_ORANGE);

                } else if ("In Consultation".equalsIgnoreCase(val)) {

                    l.setForeground(COLOR_PRIMARY_BLUE);

                } else if ("Completed".equalsIgnoreCase(val)) {

                    l.setForeground(COLOR_CYAN);

                }

                return l;

            }

        });



        JScrollPane pane = new JScrollPane(table);

        pane.getViewport().setBackground(COLOR_CARD_WHITE);

        pane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));



        JPanel queueControlBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        queueControlBar.setOpaque(false);



        JComboBox<String> statusSelector = createStyledComboBox(new JComboBox<>(new String[]{"Waiting", "In Consultation", "Completed"}));

        JButton updateStatusBtn = createStyledButton("Update Patient Status", COLOR_ORANGE, Color.WHITE);



        queueControlBar.add(createStyledLabel("Update Queue Status:"));

        queueControlBar.add(statusSelector);

        queueControlBar.add(updateStatusBtn);



        tablePanel.add(pane, BorderLayout.CENTER);

        tablePanel.add(queueControlBar, BorderLayout.SOUTH);



        panel.add(form, BorderLayout.NORTH);

        panel.add(tablePanel, BorderLayout.CENTER);



        bookBtn.addActionListener(e -> {

            if (appPatientCombo.getItemCount() > 0 && appDoctorCombo.getItemCount() > 0) {

                String pName = (String) appPatientCombo.getSelectedItem();

                String dName = (String) appDoctorCombo.getSelectedItem();

                String dDate = dateField.getText().trim();

                String dTime = timeField.getText().trim();

                String initialStatus = "Waiting";



                Appointment app = new Appointment(pName, dName, dDate, dTime, initialStatus);

                appointmentList.add(app);



                appointmentTableModel.addRow(new Object[]{pName, dName, dDate, dTime, initialStatus});

                JOptionPane.showMessageDialog(this, "Appointment Booked!");

            } else {

                JOptionPane.showMessageDialog(this, "Please select a registered Patient and Doctor!");

            }

        });



        updateStatusBtn.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow >= 0) {

                String newStatus = (String) statusSelector.getSelectedItem();

                appointmentTableModel.setValueAt(newStatus, selectedRow, 4);

                appointmentList.get(selectedRow).setStatus(newStatus);

                JOptionPane.showMessageDialog(this, "Patient Status Updated: " + newStatus);

            } else {

                JOptionPane.showMessageDialog(this, "Please select an appointment row first!");

            }

        });



        return panel;

    }



    private JPanel createStaffShiftPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_STAFF);

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel formCard = new JPanel(new GridLayout(2, 5, 8, 8));

        formCard.setBackground(new Color(248, 250, 255));

        formCard.setBorder(createCustomTitledBorder("Assign New Staff & Roster", new Color(99, 102, 241)));



        JTextField staffNameField = createStyledTextField("", new Color(59, 130, 246));

        staffNameField.setBackground(new Color(239, 246, 255));

        staffNameField.setForeground(new Color(30, 64, 175));

        staffNameField.setCaretColor(new Color(37, 99, 235));

        staffNameField.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(new Color(59, 130, 246), 2),

                BorderFactory.createEmptyBorder(5, 8, 5, 8)

        ));



        JTextField roleField = createStyledTextField("Staff Nurse", new Color(139, 92, 246));

        roleField.setBackground(new Color(245, 240, 255));

        roleField.setForeground(new Color(109, 40, 217));

        roleField.setCaretColor(new Color(124, 58, 237));

        roleField.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(new Color(139, 92, 246), 2),

                BorderFactory.createEmptyBorder(5, 8, 5, 8)

        ));



        JComboBox<String> shiftCombo = createStyledComboBox(new JComboBox<>(

                new String[]{"Morning (8AM-4PM)", "Evening (4PM-12AM)", "Night (12AM-8AM)"})

        );

        shiftCombo.setBackground(new Color(255, 247, 237));

        shiftCombo.setForeground(new Color(194, 65, 12));

        shiftCombo.setBorder(BorderFactory.createLineBorder(new Color(249, 115, 22), 2));



        JComboBox<String> statusCombo = createStyledComboBox(new JComboBox<>(

                new String[]{"On-Duty", "On-Call", "Off-Duty"})

        );

        statusCombo.setBackground(new Color(236, 253, 245));

        statusCombo.setForeground(new Color(5, 150, 105));

        statusCombo.setBorder(BorderFactory.createLineBorder(new Color(16, 185, 129), 2));



        JButton addStaffBtn = createStyledButton("Add To Duty Roster", new Color(79, 70, 229), Color.WHITE);



        JLabel staffNameLabel = createStyledLabel("Staff Name:");

        staffNameLabel.setForeground(new Color(37, 99, 235));



        JLabel roleLabel = createStyledLabel("Role/Designation:");

        roleLabel.setForeground(new Color(124, 58, 237));



        JLabel shiftLabel = createStyledLabel("Assigned Shift:");

        shiftLabel.setForeground(new Color(234, 88, 12));



        JLabel statusLabel = createStyledLabel("Duty Status:");

        statusLabel.setForeground(new Color(5, 150, 105));



        formCard.add(staffNameLabel);

        formCard.add(roleLabel);

        formCard.add(shiftLabel);

        formCard.add(statusLabel);

        formCard.add(new JLabel(""));



        formCard.add(staffNameField);

        formCard.add(roleField);

        formCard.add(shiftCombo);

        formCard.add(statusCombo);

        formCard.add(addStaffBtn);



        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 15));

        centerPanel.setOpaque(false);



        JPanel rosterCard = new JPanel(new BorderLayout(10, 10));

        rosterCard.setBackground(new Color(248, 250, 255));

        rosterCard.setBorder(createCustomTitledBorder("Current Duty Roster & Status", new Color(99, 102, 241)));



        String[] cols = {"Name", "Role", "Shift Slot", "Duty Status"};



        staffTableModel = new DefaultTableModel(cols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };



        for (StaffMember sm : staffList) {

            staffTableModel.addRow(new Object[]{sm.getName(), sm.getRole(), sm.getShift(), sm.getStatus()});

        }



        JTable table = new JTable(staffTableModel);

        table.setBackground(new Color(248, 250, 252));

        table.setForeground(COLOR_TEXT_DARK);

        table.setGridColor(new Color(226, 232, 240));

        table.setRowHeight(34);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        table.setSelectionBackground(new Color(219, 234, 254));

        table.setSelectionForeground(new Color(15, 23, 42));

        table.getTableHeader().setBackground(new Color(67, 56, 202));

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));



        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {

            @Override

            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                l.setOpaque(true);

                l.setHorizontalAlignment(SwingConstants.CENTER); 

                l.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                

                if (isSelected) {

                    l.setBackground(new Color(219, 234, 254));

                    l.setForeground(new Color(15, 23, 42));

                } else {

                    if (row % 2 == 0) {

                        l.setBackground(new Color(248, 250, 252));

                    } else {

                        l.setBackground(new Color(239, 246, 255));

                    }

                    l.setForeground(new Color(30, 41, 59));

                }



                if (column == 0) {

                    l.setFont(new Font("Segoe UI", Font.BOLD, 12));

                    l.setForeground(new Color(30, 64, 175));

                }

                if (column == 1) { 

                    l.setBackground(new Color(245, 235, 255));

                    l.setForeground(new Color(109, 40, 217));

                    l.setFont(new Font("Segoe UI", Font.BOLD, 12));

                }

                if (column == 2) { 

                    String shift = String.valueOf(value);

                    if (shift.contains("Morning")) { 

                        l.setBackground(new Color(224, 242, 254));

                        l.setForeground(new Color(3, 105, 161));

                    } else if (shift.contains("Evening")) {

                        l.setBackground(new Color(255, 237, 213));

                        l.setForeground(new Color(194, 65, 12));

                    } else {

                        l.setBackground(new Color(224, 231, 255));

                        l.setForeground(new Color(55, 48, 163));

                    }

                    l.setFont(new Font("Segoe UI", Font.BOLD, 11));

                }



                if (column == 3) {

                    l.setFont(new Font("Segoe UI", Font.BOLD, 12));

                    String val = String.valueOf(value);



                    if ("On-Duty".equalsIgnoreCase(val)) {

                        l.setBackground(new Color(220, 252, 231));

                        l.setForeground(new Color(22, 101, 52));

                    } else if ("On-Call".equalsIgnoreCase(val)) {

                        l.setBackground(new Color(254, 249, 195));

                        l.setForeground(new Color(133, 77, 14));

                    } else {

                        l.setBackground(new Color(254, 226, 226));

                        l.setForeground(new Color(153, 27, 27));

                    }

                }



                return l;

            }

        });



        // Center align table headers

        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer();

        headerRenderer.setHorizontalAlignment(JLabel.CENTER);



        JScrollPane rosterScroll = new JScrollPane(table);

        rosterScroll.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 1));

        JPanel statusUpdateBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));

        statusUpdateBar.setOpaque(false);

        JComboBox<String> newStatusCombo = createStyledComboBox(new JComboBox<>(new String[]{

                "On-Duty", "On-Call", "Off-Duty"}));



        newStatusCombo.setBackground(new Color(236, 253, 245));

        newStatusCombo.setForeground(new Color(5, 150, 105));

        newStatusCombo.setBorder(BorderFactory.createLineBorder(new Color(16, 185, 129), 2));

        JButton updateStatusBtn = createStyledButton("Update Status", new Color(37, 99, 235), Color.WHITE);

        statusUpdateBar.add(createStyledLabel("Change Status:"));

        statusUpdateBar.add(newStatusCombo);

        statusUpdateBar.add(updateStatusBtn);

        rosterCard.add(rosterScroll, BorderLayout.CENTER);

        rosterCard.add(statusUpdateBar, BorderLayout.SOUTH);

        

        JPanel handoverCard = new JPanel(new BorderLayout(10, 10));

        handoverCard.setBackground(new Color(248, 250, 255));

        handoverCard.setBorder(createCustomTitledBorder("Shift Handover & Emergency Notes", new Color(99, 102, 241)));

        

        JTextArea handoverNotes = new JTextArea();

        handoverNotes.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        handoverNotes.setBackground(new Color(255, 251, 235));

        handoverNotes.setForeground(new Color(71, 85, 105));

        handoverNotes.setCaretColor(new Color(124, 58, 237));

        handoverNotes.setText("- Morning Shift Note: ICU Bed #3 patient needs ventilator check at 2:00 PM.\n"

                + "- Evening Duty Doctor: Dr. Rahman will cover emergency ward until 6:00 PM.\n");



        handoverNotes.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(new Color(245, 158, 11), 1),

                BorderFactory.createEmptyBorder(8, 8, 8, 8)));



        JScrollPane noteScroll = new JScrollPane(handoverNotes);

        noteScroll.setBorder(BorderFactory.createLineBorder(new Color(245, 158, 11), 1));

        JButton saveNotesBtn = createStyledButton("Save & Broadcast Notes", new Color(124, 58, 237), Color.WHITE);



        handoverCard.add(noteScroll, BorderLayout.CENTER);

        handoverCard.add(saveNotesBtn, BorderLayout.SOUTH);



        centerPanel.add(rosterCard);

        centerPanel.add(handoverCard);



        panel.add(formCard, BorderLayout.NORTH);

        panel.add(centerPanel, BorderLayout.CENTER);



        addStaffBtn.addActionListener(e -> {

            String name = staffNameField.getText().trim();

            String role = roleField.getText().trim();

            String shift = (String) shiftCombo.getSelectedItem();

            String status = (String) statusCombo.getSelectedItem();



            if (!name.isEmpty() && !role.isEmpty()) {

                StaffMember sm = new StaffMember(name, role, shift, status);

                staffList.add(sm);

                staffTableModel.addRow(new Object[]{name, role, shift, status});

                JOptionPane.showMessageDialog(this, "Staff Added to Duty Roster!");

                staffNameField.setText("");

            } else {

                JOptionPane.showMessageDialog(this, "Please enter staff name and role!");

            }

        });



        updateStatusBtn.addActionListener(e -> {

            int selRow = table.getSelectedRow();

            if (selRow >= 0) {

                String newStatus = (String) newStatusCombo.getSelectedItem();

                staffTableModel.setValueAt(newStatus, selRow, 3);

                staffList.get(selRow).setStatus(newStatus);

                table.repaint();

                JOptionPane.showMessageDialog(this, "Staff Status Updated!");

            } else {

                JOptionPane.showMessageDialog(this, "Please select a staff row from table!");

            }

        });



        saveNotesBtn.addActionListener(e ->

            JOptionPane.showMessageDialog(this, "Shift Handover Notes Saved Successfully!")

        );



        return panel;

    }



    private JPanel createTrackerPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setOpaque(true);

        panel.setBackground(COLOR_BG_WARD_CABIN); 

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));

        filterPanel.setBackground(COLOR_CARD_TEAL);

        filterPanel.setBorder(createCustomTitledBorder("Filter Cabin & Ward Sub-Categories", COLOR_PRIMARY_BLUE));



        JComboBox<String> categoryFilter = createStyledComboBox(new JComboBox<>(new String[]{

            "All Categories", "Cabin", "Ward", "VIP Single", "Deluxe AC", "Double AC", "Non-AC Cabin",

            "Male Ward", "Female Ward", "Pediatric (Child) Ward", "Isolation Ward"

        }));



        filterPanel.add(createStyledLabel("Filter by Type / Sub-category:"));

        filterPanel.add(categoryFilter);



        String[] trackerCols = {

            "ID", "Category", "Sub-Category", "Status", 

            "Patient Identifier (Tag)", "Admission Date", "Assigned Staff", "Life Support & Equipment"

        };



        trackerTableModel = new DefaultTableModel(trackerCols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) { return false; }

        };



        JTable trackerTable = new JTable(trackerTableModel);

        trackerTable.getTableHeader().setBackground(COLOR_PRIMARY_BLUE);

        trackerTable.getTableHeader().setForeground(Color.WHITE);

        trackerTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        trackerTable.setGridColor(COLOR_BORDER);

        trackerTable.setRowHeight(32);

        trackerTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        trackerTable.setSelectionBackground(new Color(219, 234, 254));

        trackerTable.setSelectionForeground(COLOR_TEXT_DARK);



        trackerTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {

            @Override

            public Component getTableCellRendererComponent(

                JTable table, Object value,

                boolean isSelected, boolean hasFocus,

                int row, int column) {



                JLabel label = (JLabel) super.getTableCellRendererComponent(

                    table, value, isSelected, hasFocus, row, column);



                label.setHorizontalAlignment(SwingConstants.CENTER); 

                label.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));



                if (isSelected) {

                    label.setBackground(new Color(219, 234, 254));

                    label.setForeground(COLOR_TEXT_DARK);

                } else if (row % 2 == 0) {

                    label.setBackground(new Color(248, 251, 255));

                    label.setForeground(COLOR_TEXT_DARK);

                } else {

                    label.setBackground(new Color(240, 253, 250));

                    label.setForeground(COLOR_TEXT_DARK);

                }



                return label;

            }

        });



        // Center align headers

        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) trackerTable.getTableHeader().getDefaultRenderer();

        headerRenderer.setHorizontalAlignment(JLabel.CENTER);



        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(trackerTableModel);

        trackerTable.setRowSorter(sorter);



        refreshTrackerTable();



        JScrollPane scrollPane = new JScrollPane(trackerTable);

        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));



        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        actionPanel.setOpaque(false);



        JButton admitBtn = createStyledButton("Admit / Assign Patient", COLOR_VIOLET, Color.WHITE);

        JButton releaseBtn = createStyledButton("Discharge Patient", COLOR_RED, Color.WHITE);

        JButton addNewBedBtn = createStyledButton("Add New Room/Bed", COLOR_PRIMARY_BLUE, Color.WHITE);



        actionPanel.add(admitBtn);

        actionPanel.add(releaseBtn);

        actionPanel.add(addNewBedBtn);



        panel.add(filterPanel, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(actionPanel, BorderLayout.SOUTH);



        categoryFilter.addActionListener(e -> {

            String selected = (String) categoryFilter.getSelectedItem();

            if (selected == null || selected.equals("All Categories")) {

                sorter.setRowFilter(null);

            } else if (selected.equals("Cabin") || selected.equals("Ward")) {

                sorter.setRowFilter(RowFilter.regexFilter("(?i)^" + selected + "$", 1));

            } else {

                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(selected), 2));

            }

        });



        admitBtn.addActionListener(e -> {

            int selRow = trackerTable.getSelectedRow();

            if (selRow < 0) {

                JOptionPane.showMessageDialog(this, "Please select a Cabin or Bed from the table first!");

                return;

            }



            int modelRow = trackerTable.convertRowIndexToModel(selRow);

            Bed bed = dashboardState.getBedList().get(modelRow);



            if (bed.isOccupied()) {

                JOptionPane.showMessageDialog(this, "This Bed/Cabin is already occupied!", "Error", JOptionPane.ERROR_MESSAGE);

                return;

            }



            JTextField pIdNameField = new JTextField();

            JTextField dateField = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));

            JTextField staffField = new JTextField("Dr. Rahman / Nurse Sarah");



            Object[] inputFields = {

                "Patient Identifier (ID / Name):", pIdNameField,

                "Admission Date (YYYY-MM-DD):", dateField,

                "Assigned Doctor / Nurse:", staffField

            };



            int option = JOptionPane.showConfirmDialog(this, inputFields, "Admit Patient to " + bed.getId(), JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION && !pIdNameField.getText().trim().isEmpty()) {

                bed.assignPatient(pIdNameField.getText().trim(), dateField.getText().trim(), staffField.getText().trim());

                refreshTrackerTable();

                updateKpiLabels();

                JOptionPane.showMessageDialog(this, "Patient Admitted & Assigned to " + bed.getId() + " Successfully!");

            }

        });



        releaseBtn.addActionListener(e -> {

            int selRow = trackerTable.getSelectedRow();

            if (selRow < 0) {

                JOptionPane.showMessageDialog(this, "Please select an occupied Cabin or Bed from the table!");

                return;

            }



            int modelRow = trackerTable.convertRowIndexToModel(selRow);

            Bed bed = dashboardState.getBedList().get(modelRow);



            if (!bed.isOccupied()) {

                JOptionPane.showMessageDialog(this, "This Bed/Cabin is already vacant!", "Warning", JOptionPane.WARNING_MESSAGE);

                return;

            }



            int confirm = JOptionPane.showConfirmDialog(this, "Discharge patient " + bed.getPatientIdName() + " from " + bed.getId() + "?", "Confirm Discharge", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {

                bed.releasePatient();

                refreshTrackerTable();

                updateKpiLabels();

                JOptionPane.showMessageDialog(this, "Patient Discharged. Bed is now Available.");

            }

        });



        addNewBedBtn.addActionListener(e -> {

            JTextField bedIdField = new JTextField();

            JComboBox<String> mainCatCombo = new JComboBox<>(new String[]{"Cabin", "Ward"});

            JComboBox<String> subCatCombo = new JComboBox<>(new String[]{

                "VIP Single", "Deluxe AC", "Double AC", "Non-AC Cabin",

                "Male Ward", "Female Ward", "Pediatric (Child) Ward", "Isolation Ward"

            });

            JCheckBox ventCheck = new JCheckBox("Ventilator Support");

            JCheckBox monCheck = new JCheckBox("Patient Monitor");

            JCheckBox oxyCheck = new JCheckBox("Central Oxygen");



            Object[] addFields = {

                "Bed/Cabin ID (e.g. C-105, W-205):", bedIdField,

                "Category:", mainCatCombo,

                "Sub-Category:", subCatCombo,

                "Equipment Support:", ventCheck, monCheck, oxyCheck

            };



            int option = JOptionPane.showConfirmDialog(this, addFields, "Add New Room / Bed", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION && !bedIdField.getText().trim().isEmpty()) {

                Bed newBed = new Bed(

                    bedIdField.getText().trim(),

                    (String) mainCatCombo.getSelectedItem(),

                    (String) subCatCombo.getSelectedItem(),

                    ventCheck.isSelected(),

                    monCheck.isSelected(),

                    oxyCheck.isSelected()

                );

                dashboardState.getBedList().add(newBed);

                refreshTrackerTable();

                updateKpiLabels();

                JOptionPane.showMessageDialog(this, "New Room/Bed Added Successfully!");

            }

        });



        return panel;

    }



    private void refreshTrackerTable() {

        if (trackerTableModel == null) return;

        trackerTableModel.setRowCount(0);

        for (Bed bed : dashboardState.getBedList()) {

            trackerTableModel.addRow(new Object[]{

                bed.getId(),

                bed.getMainCategory(),

                bed.getSubCategory(),

                bed.isOccupied() ? "Occupied" : "Available",

                bed.getPatientIdName(),

                bed.getAdmissionDate(),

                bed.getAssignedStaff(),

                bed.getSupportSummary()

            });

        }

    }



    private JPanel createBillingPanel() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setOpaque(true);

        mainPanel.setBackground(BILL_BG);

        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));



        JPanel billingHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));

        billingHeader.setOpaque(false);



        java.net.URL logoUrl = getClass().getResource("/images/hospitalpng.png");

        if (logoUrl != null) {

            ImageIcon logoIcon = new ImageIcon(logoUrl);

            Image logoImage = logoIcon.getImage().getScaledInstance(120, 60, Image.SCALE_SMOOTH);

            JLabel logoLabel = new JLabel(new ImageIcon(logoImage));

            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);

            billingHeader.add(logoLabel);

        }



        JLabel billingTitle = new JLabel("Billing Terminal & Advanced Invoice Generator");

        billingTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        billingTitle.setForeground(COLOR_PRIMARY_BLUE);

        billingHeader.add(billingTitle);



        JPanel formCard = new JPanel(new GridBagLayout());

        formCard.setBackground(Color.WHITE);

        formCard.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(BILL_BLUE, 1),

                BorderFactory.createEmptyBorder(8, 10, 10, 10)

        ));



        GridBagConstraints headerGbc = new GridBagConstraints();

        headerGbc.gridx = 0; headerGbc.gridy = 0;

        headerGbc.gridwidth = 4;

        headerGbc.weightx = 1.0;

        headerGbc.fill = GridBagConstraints.HORIZONTAL;

        headerGbc.anchor = GridBagConstraints.WEST;

        headerGbc.insets = new Insets(0, 0, 12, 0);



        formCard.add(billingHeader, headerGbc);

        

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(6, 4, 6, 4);

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.anchor = GridBagConstraints.WEST;



        JTextField docFee = createStyledTextField("1000", COLOR_PRIMARY_BLUE);

        JTextField medFee = createStyledTextField("500", COLOR_PRIMARY_BLUE);

        JTextField labFee = createStyledTextField("1200", COLOR_PRIMARY_BLUE);

        JTextField depositField = createStyledTextField("0", COLOR_PRIMARY_BLUE);

        JTextField taxRateField = createStyledTextField("5", COLOR_PRIMARY_BLUE);

        JTextField discountField = createStyledTextField("0", COLOR_PRIMARY_BLUE);



        docFee.setBackground(BILL_GREEN_LIGHT);

        docFee.setBorder(BorderFactory.createLineBorder(new Color(134, 239, 172), 1));

        medFee.setBackground(BILL_ORANGE_LIGHT);

        medFee.setBorder(BorderFactory.createLineBorder(new Color(253, 186, 116), 1));

        labFee.setBackground(BILL_PURPLE_LIGHT);

        labFee.setBorder(BorderFactory.createLineBorder(new Color(196, 181, 253), 1));

        depositField.setBackground(BILL_GREEN_LIGHT);

        depositField.setBorder(BorderFactory.createLineBorder(new Color(134, 239, 172), 1));

        taxRateField.setBackground(BILL_CYAN_LIGHT);

        taxRateField.setBorder(BorderFactory.createLineBorder(new Color(103, 232, 249), 1));

        discountField.setBackground(BILL_PINK_LIGHT);

        discountField.setBorder(BorderFactory.createLineBorder(new Color(249, 168, 212), 1));



        JComboBox<String> paymentMethodCombo = createStyledComboBox(new JComboBox<>(

                new String[]{"Cash", "Credit/Debit Card", "bKash / Nagad", "Insurance Claims"}));

        

        JTextField cabinDaysField = new JTextField("0", 3);

        cabinDaysField.setBackground(COLOR_INPUT_BG);

        cabinDaysField.setForeground(COLOR_TEXT_DARK);

        cabinDaysField.setHorizontalAlignment(JTextField.CENTER);

        

        JButton cabinPlus = createStyledButton("+", BILL_BLUE, Color.WHITE);

        JButton cabinMinus = createStyledButton("-", BILL_BLUE, Color.WHITE);

        JPanel cabinControlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));

        cabinControlPanel.setOpaque(false);

        cabinControlPanel.add(cabinMinus);

        cabinControlPanel.add(cabinDaysField);

        cabinControlPanel.add(cabinPlus);



        JTextField wardDaysField = new JTextField("0", 3);

        wardDaysField.setBackground(COLOR_INPUT_BG);

        wardDaysField.setForeground(COLOR_TEXT_DARK);

        wardDaysField.setHorizontalAlignment(JTextField.CENTER);



        JButton wardPlus = createStyledButton("+", BILL_PURPLE, Color.WHITE);

        JButton wardMinus = createStyledButton("-", BILL_PURPLE, Color.WHITE);

        JPanel wardControlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));

        wardControlPanel.setOpaque(false);

        wardControlPanel.add(wardMinus);

        wardControlPanel.add(wardDaysField);

        wardControlPanel.add(wardPlus);



        String[] billOptions = {

                "Custom Comprehensive Bill",

                "Standard Cabin Package (4500 Tk/d)",

                "Standard General Ward Package (1200 Tk/d)"

        };



        JComboBox<String> billtypecombo = createStyledComboBox(new JComboBox<>(billOptions));

        JButton calcBtn = createStyledButton("Generate Invoice Receipt", BILL_BLUE, Color.WHITE);

        calcBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));



        gbc.gridy = 1; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Patient Name:"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(createStyledComboBox(billPatientCombo), gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Bill Package:"), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(billtypecombo, gbc);



        gbc.gridy = 2; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Doctor Fee (Tk):"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(docFee, gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Medicine Fee (Tk):"), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(medFee, gbc);



        gbc.gridy = 3; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Lab & Test Fee (Tk):"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(labFee, gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Advance Deposit (Tk):"), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(depositField, gbc);



        gbc.gridy = 4; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Cabin Stay (Days):"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(cabinControlPanel, gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Ward Stay (Days):"), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(wardControlPanel, gbc);



        gbc.gridy = 5; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("VAT / Tax (%):"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(taxRateField, gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Discount (Tk):"), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(discountField, gbc);



        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));

        btnPanel.setOpaque(false);

        btnPanel.add(calcBtn);



        gbc.gridy = 6; gbc.gridx = 0; gbc.weightx = 0.08;

        formCard.add(createStyledLabel("Payment Method:"), gbc);

        gbc.gridx = 1; gbc.weightx = 0.42;

        formCard.add(paymentMethodCombo, gbc);

        gbc.gridx = 2; gbc.weightx = 0.08;

        formCard.add(new JLabel(""), gbc);

        gbc.gridx = 3; gbc.weightx = 0.42;

        formCard.add(btnPanel, gbc);



        JTextArea receipt = new JTextArea();

        receipt.setEditable(false);

        receipt.setFont(new Font("Monospaced", Font.BOLD, 13));

        receipt.setBackground(COLOR_CARD_WHITE);

        receipt.setForeground(COLOR_TEXT_DARK);

        receipt.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(BILL_BLUE, 1),

                BorderFactory.createEmptyBorder(15, 15, 15, 15)

        ));



        receipt.setRows(16);

        JScrollPane scrollPane = new JScrollPane(receipt);

        scrollPane.setPreferredSize(new Dimension(950, 360));



        JPanel invoiceContainer = new JPanel(new BorderLayout());

        invoiceContainer.setBackground(BILL_BLUE_LIGHT);

        invoiceContainer.setBorder(BorderFactory.createEmptyBorder(6, 0, 0, 0));



        JPanel invoiceCard = new JPanel(new BorderLayout());

        invoiceCard.setBackground(Color.WHITE);

        invoiceCard.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(BILL_BLUE, 1),

                BorderFactory.createEmptyBorder(5, 5, 5, 5)

        ));



        JLabel invoiceTitle = new JLabel("CAREPULSE  •  INVOICE RECEIPT", SwingConstants.CENTER);

        invoiceTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));

        invoiceTitle.setForeground(Color.WHITE);

        invoiceTitle.setOpaque(true);

        invoiceTitle.setBackground(BILL_BLUE);

        invoiceTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));



        invoiceCard.add(invoiceTitle, BorderLayout.NORTH);

        invoiceCard.add(scrollPane, BorderLayout.CENTER);



        invoiceContainer.add(invoiceCard, BorderLayout.CENTER);



        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setOpaque(false);

        topPanel.add(formCard, BorderLayout.CENTER);



        mainPanel.add(topPanel, BorderLayout.NORTH);

        mainPanel.add(invoiceContainer, BorderLayout.CENTER);



        cabinPlus.addActionListener(e -> {

            try {

                cabinDaysField.setText(String.valueOf(Integer.parseInt(cabinDaysField.getText().trim()) + 1));

            } catch (Exception ex) {

                cabinDaysField.setText("1");

            }

        });



        cabinMinus.addActionListener(e -> {

            try {

                int v = Integer.parseInt(cabinDaysField.getText().trim());

                if (v > 0) cabinDaysField.setText(String.valueOf(v - 1));

            } catch (Exception ex) {

                cabinDaysField.setText("0");

            }

        });



        wardPlus.addActionListener(e -> {

            try {

                wardDaysField.setText(String.valueOf(Integer.parseInt(wardDaysField.getText().trim()) + 1));

            } catch (Exception ex) {

                wardDaysField.setText("1");

            }

        });



        wardMinus.addActionListener(e -> {

            try {

                int v = Integer.parseInt(wardDaysField.getText().trim());

                if (v > 0) wardDaysField.setText(String.valueOf(v - 1));

            } catch (Exception ex) {

                wardDaysField.setText("0");

            }

        });



        calcBtn.addActionListener(e -> {

            if (billPatientCombo.getItemCount() == 0) {

                JOptionPane.showMessageDialog(this, "Please register a patient first!");

                return;

            }



            try {

                int selectedIndex = billtypecombo.getSelectedIndex();

                int cDays = Integer.parseInt(cabinDaysField.getText().trim());

                int wDays = Integer.parseInt(wardDaysField.getText().trim());

                double deposit = Double.parseDouble(depositField.getText().trim());

                double taxPercent = Double.parseDouble(taxRateField.getText().trim());

                double discount = Double.parseDouble(discountField.getText().trim());

                String payMethod = (String) paymentMethodCombo.getSelectedItem();



                Bill bill;

                if (selectedIndex == 1) { 

                    bill = new CabinBill(cDays);

                } else if (selectedIndex == 2) {

                    bill = new GeneralBill(wDays);

                } else {

                    double dFee = Double.parseDouble(docFee.getText().trim());

                    double mFee = Double.parseDouble(medFee.getText().trim());

                    double lFee = Double.parseDouble(labFee.getText().trim());

                    bill = new Billing(dFee, mFee, cDays, 4500.0, wDays, 1200.0, lFee);

                }



                double subtotal = bill.calculateBill();

                double taxAmount = (subtotal * taxPercent) / 100.0;

                double grandTotal = (subtotal + taxAmount) - discount;

                double balance = deposit - grandTotal;



                String invoiceId = "INV-2026-" + (1000 + new Random().nextInt(9000));

                String dateStr = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());



                String output =

                        "==================================================================\n" +

                        "                   CAREPULSE HOSPITAL RECEIPT                   \n" +

                        "==================================================================\n" +

                        " Invoice ID     : " + invoiceId + "\n" +

                        " Date & Time    : " + dateStr + "\n" +

                        " Patient Name   : " + billPatientCombo.getSelectedItem() + "\n" +

                        " Payment Method : " + payMethod + "\n" +

                        "------------------------------------------------------------------\n" +

                        " Subtotal Bill  : " + String.format("%.2f", subtotal) + " Tk\n" +

                        " VAT / Tax (" + taxPercent + "%) : +" + String.format("%.2f", taxAmount) + " Tk\n" +

                        " Discount Amount: -" + String.format("%.2f", discount) + " Tk\n" +

                        "------------------------------------------------------------------\n" +

                        " Grand Total    : " + String.format("%.2f", grandTotal) + " Tk\n" +

                        " Advance Paid   : " + String.format("%.2f", deposit) + " Tk\n" +

                        "------------------------------------------------------------------\n";



                if (balance >= 0) {

                    output += " Change Due     : " + String.format("%.2f", balance) + " Tk\n";

                } else {

                    output += " Amount Due     : " + String.format("%.2f", Math.abs(balance)) + " Tk (Payable)\n";

                }



                output += "==================================================================\n";

                receipt.setText(output);



            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this, "Please enter valid numeric values!");

            }

        });



        return mainPanel;

    }



    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    private static final class LoginFrame extends JFrame {
        private final JTextField usernameField = new JTextField(20);
        private final JPasswordField passwordField = new JPasswordField(20);

        LoginFrame() {
            setTitle("CarePulse - Login");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(440, 400);
            setResizable(false);
            setLocationRelativeTo(null);

            JPanel background = new JPanel(new GridBagLayout());
            background.setBackground(new Color(239, 246, 255));
            JPanel card = new JPanel(new GridBagLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(203, 213, 225)),
                    BorderFactory.createEmptyBorder(28, 32, 28, 32)));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridwidth = 2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(7, 0, 7, 0);

            JLabel title = new JLabel("CarePulse Hospital", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 24));
            title.setForeground(COLOR_PRIMARY_BLUE);
            gbc.gridy = 0;
            card.add(title, gbc);

            JLabel subtitle = new JLabel("Sign in to continue", SwingConstants.CENTER);
            subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            subtitle.setForeground(COLOR_SLATE);
            gbc.gridy = 1;
            gbc.insets = new Insets(0, 0, 18, 0);
            card.add(subtitle, gbc);

            gbc.gridwidth = 1;
            gbc.insets = new Insets(7, 0, 7, 10);
            gbc.gridx = 0;
            gbc.gridy = 2;
            card.add(new JLabel("Username"), gbc);
            gbc.gridx = 1;
            gbc.insets = new Insets(7, 0, 7, 0);
            card.add(usernameField, gbc);

            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.insets = new Insets(7, 0, 7, 10);
            card.add(new JLabel("Password"), gbc);
            gbc.gridx = 1;
            gbc.insets = new Insets(7, 0, 7, 0);
            card.add(passwordField, gbc);

            usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            usernameField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
            passwordField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER), BorderFactory.createEmptyBorder(8, 10, 8, 10)));

            JButton loginButton = new JButton("Login");
            loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            loginButton.setBackground(COLOR_PRIMARY_BLUE);
            loginButton.setForeground(Color.WHITE);
            loginButton.setFocusPainted(false);
            loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            gbc.gridx = 0;
            gbc.gridy = 4;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(18, 0, 0, 0);
            card.add(loginButton, gbc);

            JButton signupButton = new JButton("Create an account / Sign up");
            signupButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            signupButton.setForeground(COLOR_PRIMARY_BLUE);
            signupButton.setBorderPainted(false);
            signupButton.setContentAreaFilled(false);
            gbc.gridy = 5;
            gbc.insets = new Insets(4, 0, 0, 0);
            card.add(signupButton, gbc);

            loginButton.addActionListener(e -> authenticate());
            signupButton.addActionListener(e -> signup());
            passwordField.addActionListener(e -> authenticate());
            usernameField.addActionListener(e -> passwordField.requestFocusInWindow());

            background.add(card);
            setContentPane(background);
            getRootPane().setDefaultButton(loginButton);
        }

        private void authenticate() {
            String username = usernameField.getText().trim();
            char[] enteredPassword = passwordField.getPassword();
            boolean valid = false;
            try {
                if (LOGIN_USERNAME.equals(username) && LOGIN_PASSWORD.equals(new String(enteredPassword))) {
                    valid = true; // Keep the original demo administrator login available.
                } else {
                    try (Connection connection = database.DBConnection.getConnection();
                         PreparedStatement statement = connection.prepareStatement(
                                 "SELECT password_salt, password_hash FROM app_user WHERE username = ?")) {
                        statement.setString(1, username);
                        try (ResultSet result = statement.executeQuery()) {
                            if (result.next()) {
                                byte[] salt = Base64.getDecoder().decode(result.getString("password_salt"));
                                String storedHash = result.getString("password_hash");
                                valid = storedHash.equals(hashPassword(enteredPassword, salt));
                            }
                        }
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not check account. Make sure MySQL is running and run database/database.sql.",
                        "Database error", JOptionPane.ERROR_MESSAGE);
            }
            java.util.Arrays.fill(enteredPassword, '\0');

            if (valid) {
                dispose();
                new Swing().setVisible(true);
            } else {
                passwordField.setText("");
                JOptionPane.showMessageDialog(this,
                        "Incorrect username or password.", "Login failed", JOptionPane.ERROR_MESSAGE);
                passwordField.requestFocusInWindow();
            }
        }

        private void signup() {
            JTextField newUsername = new JTextField(18);
            JPasswordField newPassword = new JPasswordField(18);
            JPasswordField confirmPassword = new JPasswordField(18);
            JPanel form = new JPanel(new java.awt.GridLayout(0, 1, 4, 4));
            form.add(new JLabel("Choose a username")); form.add(newUsername);
            form.add(new JLabel("Choose a password (at least 6 characters)")); form.add(newPassword);
            form.add(new JLabel("Confirm password")); form.add(confirmPassword);
            if (JOptionPane.showConfirmDialog(this, form, "Create account", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;

            String username = newUsername.getText().trim();
            char[] password = newPassword.getPassword();
            char[] confirmation = confirmPassword.getPassword();
            if (username.isEmpty() || username.length() > 50 || password.length < 6) {
                JOptionPane.showMessageDialog(this, "Enter a username (up to 50 characters) and a password of at least 6 characters.");
                return;
            }
            if (!java.util.Arrays.equals(password, confirmation)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.");
                return;
            }
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            try (Connection connection = database.DBConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "INSERT INTO app_user (username, password_salt, password_hash) VALUES (?, ?, ?)")) {
                statement.setString(1, username);
                statement.setString(2, Base64.getEncoder().encodeToString(salt));
                statement.setString(3, hashPassword(password, salt));
                statement.executeUpdate();
                usernameField.setText(username);
                passwordField.setText("");
                JOptionPane.showMessageDialog(this, "Account created. Please log in with your new username and password.");
            } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
                JOptionPane.showMessageDialog(this, "That username is already in use.", "Sign up failed", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Could not create account. Make sure MySQL is running and run database/database.sql.",
                        "Database error", JOptionPane.ERROR_MESSAGE);
            } finally {
                java.util.Arrays.fill(password, '\0');
                java.util.Arrays.fill(confirmation, '\0');
            }
        }

        private static String hashPassword(char[] password, byte[] salt) throws Exception {
            java.security.spec.PBEKeySpec spec = new java.security.spec.PBEKeySpec(password, salt, 120000, 256);
            try {
                return Base64.getEncoder().encodeToString(
                        javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded());
            } finally {
                spec.clearPassword();
            }
        }
    }

}

