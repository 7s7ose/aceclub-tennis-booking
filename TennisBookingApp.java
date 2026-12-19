import javax.swing.*;

import javax.swing.border.*;

import javax.swing.table.DefaultTableCellRenderer;

import javax.swing.table.DefaultTableModel;

import java.awt.*;

import java.awt.event.*;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;

import java.util.ArrayList;

import java.util.List;



public class TennisBookingApp extends JFrame {



    private static final Color PRIMARY_COLOR = new Color(25, 118, 210);

    private static final Color PRIMARY_DARK  = new Color(13, 71, 161);

    private static final Color ACCENT_GREEN  = new Color(46, 125, 50);

    private static final Color DANGER_RED    = new Color(198, 40, 40);

    private static final Color BG_LIGHT      = new Color(245, 247, 250);

    private static final Color CARD_BG       = Color.WHITE;

    private static final Color TEXT_DARK     = new Color(33, 37, 41);

    private static final Color TEXT_MUTED    = new Color(108, 117, 125);



    static class Court {

        int id;

        String name;

        String surface;



        Court(int id, String name, String surface) {

            this.id = id;

            this.name = name;

            this.surface = surface;

        }

    }



    static class Booking {

        String memberId;

        String memberName;

        int courtId;

        String courtName;

        String surface;

        String date;

        String timeSlot;



        Booking(String memberId, String memberName, int courtId, String courtName,

                String surface, String date, String timeSlot) {

            this.memberId = memberId;

            this.memberName = memberName;

            this.courtId = courtId;

            this.courtName = courtName;

            this.surface = surface;

            this.date = date;

            this.timeSlot = timeSlot;

        }

    }



    private final List<Court> courts = new ArrayList<>();

    private final List<Booking> allBookings = new ArrayList<>();

    private final List<String> complaints = new ArrayList<>();

    private final List<String> tournaments = new ArrayList<>();



    private String currentMemberId = "";

    private String currentMemberName = "";



    private CardLayout cardLayout;

    private JPanel mainContainer;

    private JTextField txtMemberId;

    private JTextField txtMemberName;

    private JLabel lblWelcomeUser;

    private JLabel lblStatusBanner;

    private JComboBox<String> cmbSurfaceFilter;

    private JComboBox<String> cmbDate;

    private JComboBox<String> cmbTimeSlot;

    private DefaultTableModel courtsTableModel;

    private JTable courtsTable;

    private DefaultTableModel myBookingsTableModel;

    private JTable myBookingsTable;



    public TennisBookingApp() {

        initData();

        initUI();

    }



    private void initData() {

        courts.add(new Court(1, "Court 01", "Artificial Grass"));

        courts.add(new Court(2, "Court 02", "Artificial Grass"));

        courts.add(new Court(3, "Court 03", "Artificial Grass"));

        courts.add(new Court(4, "Court 04", "Artificial Grass"));

        courts.add(new Court(5, "Court 05", "Hard"));

        courts.add(new Court(6, "Court 06", "Hard"));

        courts.add(new Court(7, "Court 07", "Grass"));

        courts.add(new Court(8, "Court 08", "Grass"));

        courts.add(new Court(9, "Court 09", "Grass"));

        courts.add(new Court(10, "Court 10", "Grass"));



        String tomorrow = LocalDate.now().plusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        allBookings.add(new Booking("M-205", "Sara Ahmed", 1, "Court 01", "Artificial Grass", tomorrow, "10:00 - 12:00 (2h)"));

        allBookings.add(new Booking("M-310", "Omar Ali", 5, "Court 05", "Hard", tomorrow, "16:00 - 18:00 (2h)"));

    }



    private void initUI() {

        setTitle("AceClub Tennis Court Booking System (HCI Project)");

        setSize(980, 660);

        setMinimumSize(new Dimension(880, 580));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);



        cardLayout = new CardLayout();

        mainContainer = new JPanel(cardLayout);

        mainContainer.add(createLoginScreen(), "LOGIN");

        mainContainer.add(createDashboardScreen(), "DASHBOARD");



        add(mainContainer);

        cardLayout.show(mainContainer, "LOGIN");

    }



    private JPanel createLoginScreen() {

        JPanel wrapper = new JPanel(new GridBagLayout());

        wrapper.setBackground(BG_LIGHT);



        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(CARD_BG);

        card.setBorder(new CompoundBorder(

                new LineBorder(new Color(222, 226, 230), 1, true),

                new EmptyBorder(35, 45, 35, 45)

        ));

        card.setPreferredSize(new Dimension(420, 410));



        JLabel iconLabel = new JLabel("", SwingConstants.CENTER);

        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);



        JLabel title = new JLabel("AceClub Tennis Booking");

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        title.setForeground(PRIMARY_DARK);

        title.setAlignmentX(Component.CENTER_ALIGNMENT);



        JLabel subtitle = new JLabel("Reserve your court up to 48 hours in advance | Owner ID: ADMIN");

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        subtitle.setForeground(TEXT_MUTED);

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);



        txtMemberId = createStyledTextField("e.g., M-101");

        txtMemberName = createStyledTextField("e.g., Zaid Kareem");



        JButton btnLogin = createStyledButton("Sign In to Member Portal", PRIMARY_COLOR);

        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnLogin.setMaximumSize(new Dimension(330, 42));

        btnLogin.addActionListener(e -> handleLogin());

        txtMemberName.addActionListener(e -> handleLogin());



        card.add(iconLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(title);

        card.add(Box.createVerticalStrut(5));

        card.add(subtitle);

        card.add(Box.createVerticalStrut(25));

        card.add(createFieldBlock("Club Membership ID *", txtMemberId));

        card.add(Box.createVerticalStrut(15));

        card.add(createFieldBlock("Member Full Name *", txtMemberName));

        card.add(Box.createVerticalStrut(25));

        card.add(btnLogin);



        wrapper.add(card);

        return wrapper;

    }



    private void handleLogin() {

        String id = txtMemberId.getText().trim();

        String name = txtMemberName.getText().trim();



        if (id.isEmpty() || name.isEmpty()) {

            JOptionPane.showMessageDialog(this,

                    "Please enter both your Membership ID and Full Name to continue.",

                    "Missing Information",

                    JOptionPane.WARNING_MESSAGE);

            return;

        }



        currentMemberId = id.toUpperCase();

        currentMemberName = name;

        lblWelcomeUser.setText("Welcome, " + currentMemberName + " (" + currentMemberId + ")");



        refreshCourtsTable();

        refreshMyBookingsTable();

        updateStatusBanner();

        cardLayout.show(mainContainer, "DASHBOARD");

    }



    private JPanel createDashboardScreen() {

        JPanel root = new JPanel(new BorderLayout(0, 12));

        root.setBackground(BG_LIGHT);

        root.setBorder(new EmptyBorder(15, 20, 15, 20));



        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(PRIMARY_DARK);

        header.setBorder(new EmptyBorder(14, 20, 14, 20));



        JLabel brand = new JLabel("AceClub Court Reservation System");

        brand.setFont(new Font("Segoe UI", Font.BOLD, 18));

        brand.setForeground(Color.WHITE);



        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));

        rightHeader.setOpaque(false);



        lblWelcomeUser = new JLabel("Welcome, Member");

        lblWelcomeUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        lblWelcomeUser.setForeground(new Color(224, 242, 254));



        JButton btnLogout = new JButton("Logout");

        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));

        btnLogout.setBackground(Color.WHITE);

        btnLogout.setForeground(PRIMARY_DARK);

        btnLogout.setFocusPainted(false);

        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogout.addActionListener(e -> {

            txtMemberId.setText("");

            txtMemberName.setText("");

            cardLayout.show(mainContainer, "LOGIN");

        });



        rightHeader.add(lblWelcomeUser);

        rightHeader.add(btnLogout);

        header.add(brand, BorderLayout.WEST);

        header.add(rightHeader, BorderLayout.EAST);



        lblStatusBanner = new JLabel();

        lblStatusBanner.setOpaque(true);

        lblStatusBanner.setFont(new Font("Segoe UI", Font.BOLD, 13));

        lblStatusBanner.setBorder(new EmptyBorder(10, 15, 10, 15));



        JPanel topContainer = new JPanel(new BorderLayout(0, 10));

        topContainer.setOpaque(false);

        topContainer.add(header, BorderLayout.NORTH);

        topContainer.add(lblStatusBanner, BorderLayout.SOUTH);



        JPanel centerPanel = new JPanel(new GridBagLayout());

        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;

        gbc.weightx = 1.0;

        gbc.fill = GridBagConstraints.BOTH;



        gbc.gridy = 0;

        gbc.weighty = 0.68;

        gbc.insets = new Insets(0, 0, 12, 0);

        centerPanel.add(createCourtBrowserPanel(), gbc);



        gbc.gridy = 1;

        gbc.weighty = 0.32;

        gbc.insets = new Insets(0, 0, 0, 0);

        centerPanel.add(createMyBookingPanel(), gbc);



        root.add(topContainer, BorderLayout.NORTH);

        root.add(centerPanel, BorderLayout.CENTER);

        return root;

    }



    private JPanel createCourtBrowserPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 12));

        panel.setBackground(CARD_BG);

        panel.setBorder(new CompoundBorder(

                new LineBorder(new Color(222, 226, 230), 1, true),

                new EmptyBorder(15, 18, 15, 18)

        ));



        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));

        filterBar.setBackground(new Color(248, 249, 250));

        filterBar.setBorder(new LineBorder(new Color(233, 236, 239), 1, true));



        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String day1 = LocalDate.now().plusDays(1).format(fmt);

        String day2 = LocalDate.now().plusDays(2).format(fmt);



        cmbDate = new JComboBox<>(new String[]{day1, day2});

        cmbTimeSlot = new JComboBox<>(new String[]{

                "08:00 - 10:00 (2h)",

                "10:00 - 12:00 (2h)",

                "14:00 - 16:00 (2h)",

                "16:00 - 18:00 (2h)",

                "18:00 - 20:00 (2h)",

                "20:00 - 22:00 (2h)"

        });

        cmbSurfaceFilter = new JComboBox<>(new String[]{

                "All Surfaces (10 Courts)",

                "Artificial Grass (4)",

                "Hard (2)",

                "Grass (4)"

        });



        styleComboBox(cmbDate);

        styleComboBox(cmbTimeSlot);

        styleComboBox(cmbSurfaceFilter);



        ActionListener filterListener = e -> refreshCourtsTable();

        cmbDate.addActionListener(filterListener);

        cmbTimeSlot.addActionListener(filterListener);

        cmbSurfaceFilter.addActionListener(filterListener);



        filterBar.add(new JLabel("Date (48h Window):"));

        filterBar.add(cmbDate);

        filterBar.add(new JLabel("Duration (Fixed 2h):"));

        filterBar.add(cmbTimeSlot);

        filterBar.add(new JLabel("Surface Type:"));

        filterBar.add(cmbSurfaceFilter);



        String[] columns = {"Court ID", "Court Name", "Surface Type", "Date", "Time Slot", "Status"};

        courtsTableModel = new DefaultTableModel(columns, 0) {

            @Override

            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };



        courtsTable = new JTable(courtsTableModel);

        styleTable(courtsTable);

        courtsTable.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {

            @Override

            public Component getTableCellRendererComponent(JTable table, Object value,

                                                           boolean isSelected, boolean hasFocus,

                                                           int row, int column) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                setHorizontalAlignment(SwingConstants.CENTER);

                String status = value.toString();

                if (!isSelected) {

                    if ("Available".equals(status)) {

                        c.setForeground(ACCENT_GREEN);

                        c.setFont(c.getFont().deriveFont(Font.BOLD));

                    } else {

                        c.setForeground(DANGER_RED);

                        c.setFont(c.getFont().deriveFont(Font.BOLD));

                    }

                }

                return c;

            }

        });



        JScrollPane scrollPane = new JScrollPane(courtsTable);

        scrollPane.setBorder(new LineBorder(new Color(222, 226, 230)));



        JPanel actionBar = new JPanel(new BorderLayout());

        actionBar.setOpaque(false);



        JLabel hint = new JLabel("Rule: Each member may hold only 1 active court reservation (2 hours) at a time.");

        hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));

        hint.setForeground(TEXT_MUTED);



        JButton btnBook = createStyledButton("Book & Pay", ACCENT_GREEN);

        btnBook.addActionListener(e -> handleBookCourt());



        JButton btnDetails = createStyledButton("Court Details", PRIMARY_COLOR);

        btnDetails.addActionListener(e -> showCourtDetails());



        JButton btnComplaint = createStyledButton("Report / Complaint", new Color(117, 88, 160));

        btnComplaint.addActionListener(e -> submitComplaint());



        JButton btnAdmin = createStyledButton("Owner Tools", PRIMARY_DARK);

        btnAdmin.addActionListener(e -> showOwnerTools());



        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 0));

        actionButtons.setOpaque(false);

        actionButtons.add(btnDetails);

        actionButtons.add(btnComplaint);

        actionButtons.add(btnAdmin);

        actionButtons.add(btnBook);



        actionBar.add(hint, BorderLayout.WEST);

        actionBar.add(actionButtons, BorderLayout.EAST);



        panel.add(filterBar, BorderLayout.NORTH);

        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(actionBar, BorderLayout.SOUTH);

        return panel;

    }



    private JPanel createMyBookingPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 8));

        panel.setBackground(CARD_BG);

        panel.setBorder(new CompoundBorder(

                new LineBorder(new Color(222, 226, 230), 1, true),

                new EmptyBorder(12, 18, 12, 18)

        ));



        JPanel topRow = new JPanel(new BorderLayout());

        topRow.setOpaque(false);



        JLabel title = new JLabel("My Active Reservation (Max 1 Court Allowed)");

        title.setFont(new Font("Segoe UI", Font.BOLD, 15));

        title.setForeground(TEXT_DARK);



        JButton btnCancel = createStyledButton("Cancel Active Booking", DANGER_RED);

        btnCancel.addActionListener(e -> handleCancelBooking());



        topRow.add(title, BorderLayout.WEST);

        topRow.add(btnCancel, BorderLayout.EAST);



        String[] cols = {"Member ID", "Court", "Surface", "Date", "Time Slot"};

        myBookingsTableModel = new DefaultTableModel(cols, 0) {

            @Override

            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };



        myBookingsTable = new JTable(myBookingsTableModel);

        styleTable(myBookingsTable);



        JScrollPane scroll = new JScrollPane(myBookingsTable);

        scroll.setBorder(new LineBorder(new Color(222, 226, 230)));



        panel.add(topRow, BorderLayout.NORTH);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;

    }



    private void refreshCourtsTable() {

        courtsTableModel.setRowCount(0);

        String selectedDate = (String) cmbDate.getSelectedItem();

        String selectedSlot = (String) cmbTimeSlot.getSelectedItem();

        String surfaceChoice = (String) cmbSurfaceFilter.getSelectedItem();



        for (Court c : courts) {

            if (surfaceChoice != null && !surfaceChoice.startsWith("All")) {

                if (!surfaceChoice.startsWith(c.surface)) {

                    continue;

                }

            }

            boolean booked = isCourtBooked(c.id, selectedDate, selectedSlot);

            courtsTableModel.addRow(new Object[]{

                    c.id,

                    c.name,

                    c.surface,

                    selectedDate,

                    selectedSlot,

                    booked ? "Reserved" : "Available"

            });

        }

    }



    private void refreshMyBookingsTable() {

        myBookingsTableModel.setRowCount(0);

        for (Booking b : allBookings) {

            if (b.memberId.equalsIgnoreCase(currentMemberId)) {

                myBookingsTableModel.addRow(new Object[]{

                        b.memberId,

                        b.courtName,

                        b.surface,

                        b.date,

                        b.timeSlot

                });

            }

        }

    }



    private boolean isCourtBooked(int courtId, String date, String slot) {

        for (Booking b : allBookings) {

            if (b.courtId == courtId && b.date.equals(date) && b.timeSlot.equals(slot)) {

                return true;

            }

        }

        return false;

    }



    private boolean memberHasActiveBooking(String memberId) {

        for (Booking b : allBookings) {

            if (b.memberId.equalsIgnoreCase(memberId)) {

                return true;

            }

        }

        return false;

    }



    private void updateStatusBanner() {

        if (memberHasActiveBooking(currentMemberId)) {

            lblStatusBanner.setBackground(new Color(255, 243, 205));

            lblStatusBanner.setForeground(new Color(133, 100, 4));

            lblStatusBanner.setText("Status: You currently hold 1 active reservation. Cancel it first if you wish to book another court.");

        } else {

            lblStatusBanner.setBackground(new Color(212, 237, 218));

            lblStatusBanner.setForeground(new Color(21, 87, 36));

            lblStatusBanner.setText("Status: Eligible to book 1 court for a 2-hour session within the 48-hour advance window.");

        }

    }



    private void handleBookCourt() {

        int selectedRow = courtsTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this,

                    "Please select a tennis court from the list first.",

                    "No Court Selected",

                    JOptionPane.INFORMATION_MESSAGE);

            return;

        }



        if (memberHasActiveBooking(currentMemberId)) {

            JOptionPane.showMessageDialog(this,

                    "Booking Rejected: Club policy allows only ONE active court reservation per member.\n" +

                            "Please cancel your existing reservation before booking another court.",

                    "Policy Constraint Violated",

                    JOptionPane.ERROR_MESSAGE);

            return;

        }



        String status = courtsTableModel.getValueAt(selectedRow, 5).toString();

        if (!"Available".equals(status)) {

            JOptionPane.showMessageDialog(this,

                    "This court is already reserved for the selected date and time slot.\nPlease choose an available court or another time.",

                    "Court Unavailable",

                    JOptionPane.WARNING_MESSAGE);

            return;

        }



        int courtId = (int) courtsTableModel.getValueAt(selectedRow, 0);

        String courtName = courtsTableModel.getValueAt(selectedRow, 1).toString();

        String surface = courtsTableModel.getValueAt(selectedRow, 2).toString();

        String date = courtsTableModel.getValueAt(selectedRow, 3).toString();

        String slot = courtsTableModel.getValueAt(selectedRow, 4).toString();



        if (showPaymentDialog(courtName, surface, date, slot)) {

            allBookings.add(new Booking(currentMemberId, currentMemberName, courtId, courtName, surface, date, slot));

            refreshCourtsTable();

            refreshMyBookingsTable();

            updateStatusBanner();

            JOptionPane.showMessageDialog(this,

                    "Payment completed (DEMO).\nYour reservation is confirmed for " + courtName + ".",

                    "Booking Successful",

                    JOptionPane.INFORMATION_MESSAGE);

        }

    }



    private void handleCancelBooking() {

        if (!memberHasActiveBooking(currentMemberId)) {

            JOptionPane.showMessageDialog(this,

                    "You do not have any active reservation to cancel.",

                    "No Active Booking",

                    JOptionPane.INFORMATION_MESSAGE);

            return;

        }



        int confirm = JOptionPane.showConfirmDialog(this,

                "Are you sure you want to cancel your active reservation?\nThis action cannot be undone.",

                "Confirm Cancellation",

                JOptionPane.YES_NO_OPTION,

                JOptionPane.WARNING_MESSAGE);



        if (confirm == JOptionPane.YES_OPTION) {

            allBookings.removeIf(b -> b.memberId.equalsIgnoreCase(currentMemberId));

            refreshCourtsTable();

            refreshMyBookingsTable();

            updateStatusBanner();

            JOptionPane.showMessageDialog(this,

                    "Your reservation has been cancelled. You may now book another court.",

                    "Booking Cancelled",

                    JOptionPane.INFORMATION_MESSAGE);

        }

    }



    private boolean showPaymentDialog(String court, String surface, String date, String slot) {

        JTextField holder = createStyledTextField("Cardholder name");

        JTextField number = createStyledTextField("Demo card number");

        JTextField expiry = createStyledTextField("MM/YY");

        JPasswordField cvv = new JPasswordField();

        cvv.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        cvv.setBorder(new CompoundBorder(

                new LineBorder(new Color(206, 212, 218), 1, true),

                new EmptyBorder(6, 10, 6, 10)

        ));



        JPanel form = new JPanel(new GridLayout(0, 1, 5, 5));

        form.setPreferredSize(new Dimension(330, 245));

        form.add(new JLabel("Booking: " + court + " | " + date));

        form.add(new JLabel("Surface: " + surface + " | " + slot));

        form.add(new JLabel("Cardholder name"));

        form.add(holder);

        form.add(new JLabel("Card number"));

        form.add(number);

        form.add(new JLabel("Total price: 20,000 IQD (demo price)"));

        form.add(new JLabel("Expiry date (MM/YY)"));

        form.add(expiry);

        form.add(new JLabel("CVV"));

        form.add(cvv);



        JOptionPane.showMessageDialog(this,

                "DEMO PAYMENT ONLY - Do not enter a real bank card. No card details are saved.",

                "Payment Notice",

                JOptionPane.INFORMATION_MESSAGE);



        int result = JOptionPane.showConfirmDialog(this, form, "Secure Payment (Demo)",

                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);



        if (result != JOptionPane.OK_OPTION) return false;



        if (holder.getText().trim().isEmpty() || number.getText().trim().isEmpty() ||

                expiry.getText().trim().isEmpty() || cvv.getPassword().length == 0) {

            JOptionPane.showMessageDialog(this,

                    "Please complete all payment fields.",

                    "Missing Payment Data",

                    JOptionPane.WARNING_MESSAGE);

            return false;

        }



        return JOptionPane.showConfirmDialog(this,

                "Simulate successful payment of 20,000 IQD?",

                "Confirm Payment",

                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;

    }



    private void showCourtDetails() {

        int row = courtsTable.getSelectedRow();

        if (row < 0) {

            JOptionPane.showMessageDialog(this,

                    "Select a court first.",

                    "Court Details",

                    JOptionPane.INFORMATION_MESSAGE);

            return;

        }



        String name = courtsTableModel.getValueAt(row, 1).toString();

        String surface = courtsTableModel.getValueAt(row, 2).toString();



        JPanel details = new JPanel(new BorderLayout(12, 8));

        CourtDiagram diagram = new CourtDiagram();

        diagram.setPreferredSize(new Dimension(300, 190));



        JPanel info = new JPanel(new GridLayout(0, 1, 3, 3));

        info.add(new JLabel("Court: " + name));

        info.add(new JLabel("Surface: " + surface));

        info.add(new JLabel("Playing area: 23.77 m x 10.97 m (doubles)"));

        info.add(new JLabel("Singles width: 8.23 m"));

        info.add(new JLabel("Address: AceClub, Baghdad, Iraq"));



        details.add(diagram, BorderLayout.CENTER);

        details.add(info, BorderLayout.SOUTH);



        JOptionPane.showMessageDialog(this, details, "Court Information", JOptionPane.INFORMATION_MESSAGE);

    }



    private class CourtDiagram extends JPanel {

        @Override

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setColor(new Color(42, 132, 95));

            g2.fillRoundRect(15, 12, getWidth() - 30, getHeight() - 24, 12, 12);



            g2.setColor(Color.WHITE);

            int x = 35, y = 28, w = getWidth() - 70, h = getHeight() - 56;

            g2.setStroke(new BasicStroke(2));

            g2.drawRect(x, y, w, h);

            g2.drawLine(x, y + h / 2, x + w, y + h / 2);

            g2.drawLine(x + w / 2, y, x + w / 2, y + h);

            g2.drawRect(x + 18, y, w - 36, h);

            g2.drawString("23.77 m", x + w / 2 - 20, y - 5);

            g2.drawString("10.97 m", x + w + 2, y + h / 2);

            g2.dispose();

        }

    }



    private void submitComplaint() {

        JTextField subject = new JTextField();

        JTextArea message = new JTextArea(5, 25);

        message.setLineWrap(true);

        message.setWrapStyleWord(true);



        JPanel panel = new JPanel(new BorderLayout(5, 5));

        panel.add(new JLabel("Subject:"), BorderLayout.NORTH);

        panel.add(subject, BorderLayout.CENTER);

        panel.add(new JScrollPane(message), BorderLayout.SOUTH);



        int result = JOptionPane.showConfirmDialog(this, panel, "Send a Report / Complaint", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {

            if (subject.getText().trim().isEmpty() || message.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,

                        "Enter a subject and message.",

                        "Incomplete Report",

                        JOptionPane.WARNING_MESSAGE);

                return;

            }

            complaints.add("From: " + currentMemberName + " (" + currentMemberId + ")\n"

                    + subject.getText() + "\n" + message.getText());

            JOptionPane.showMessageDialog(this,

                    "Your report has been submitted to the club owner.",

                    "Report Sent",

                    JOptionPane.INFORMATION_MESSAGE);

        }

    }



    private void showOwnerTools() {

        if (!"ADMIN".equalsIgnoreCase(currentMemberId)) {

            JOptionPane.showMessageDialog(this,

                    "Owner access only. Sign in with Membership ID ADMIN.",

                    "Access Denied",

                    JOptionPane.WARNING_MESSAGE);

            return;

        }



        String[] choices = {"Create Tournament", "View Reports", "View Tournaments"};

        int choice = JOptionPane.showOptionDialog(this,

                "Owner administration",

                "Owner Tools",

                JOptionPane.DEFAULT_OPTION,

                JOptionPane.PLAIN_MESSAGE,

                null,

                choices,

                choices[0]);



        if (choice == 0) {

            JTextField name = new JTextField();

            JTextField date = new JTextField(LocalDate.now().plusDays(7).toString());

            JTextField players = new JTextField("16");



            JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));

            form.add(new JLabel("Tournament name"));

            form.add(name);

            form.add(new JLabel("Date (YYYY-MM-DD)"));

            form.add(date);

            form.add(new JLabel("Maximum players"));

            form.add(players);



            if (JOptionPane.showConfirmDialog(this, form, "Create Tournament",

                    JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {

                if (name.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(this, "Tournament name is required.");

                    return;

                }

                tournaments.add(name.getText() + " | Date: " + date.getText() + " | Players: " + players.getText());

                JOptionPane.showMessageDialog(this, "Tournament created successfully.");

            }

        } else if (choice == 1) {

            JOptionPane.showMessageDialog(this,

                    complaints.isEmpty() ? "No reports received." : String.join("\n\n---\n\n", complaints),

                    "Received Reports",

                    JOptionPane.INFORMATION_MESSAGE);

        } else if (choice == 2) {

            JOptionPane.showMessageDialog(this,

                    tournaments.isEmpty() ? "No tournaments created." : String.join("\n", tournaments),

                    "Tournaments",

                    JOptionPane.INFORMATION_MESSAGE);

        }

    }



    private JPanel createFieldBlock(String labelText, JTextField field) {

        JPanel block = new JPanel();

        block.setLayout(new BoxLayout(block, BoxLayout.Y_AXIS));

        block.setOpaque(false);

        block.setAlignmentX(Component.CENTER_ALIGNMENT);

        block.setMaximumSize(new Dimension(330, 62));



        JLabel lbl = new JLabel(labelText);

        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));

        lbl.setForeground(TEXT_DARK);

        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);



        field.setAlignmentX(Component.LEFT_ALIGNMENT);



        block.add(lbl);

        block.add(Box.createVerticalStrut(5));

        block.add(field);

        return block;

    }



    private JTextField createStyledTextField(String tooltip) {

        JTextField tf = new JTextField();

        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        tf.setToolTipText(tooltip);

        tf.setMaximumSize(new Dimension(330, 36));

        tf.setBorder(new CompoundBorder(

                new LineBorder(new Color(206, 212, 218), 1, true),

                new EmptyBorder(6, 10, 6, 10)

        ));

        return tf;

    }



    private JButton createStyledButton(String text, Color bg) {

        JButton btn = new JButton(text);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));

        btn.setBackground(bg);

        btn.setForeground(Color.WHITE);

        btn.setContentAreaFilled(false);

        btn.setOpaque(true);

        btn.setFocusPainted(false);

        btn.setBorder(new EmptyBorder(10, 18, 10, 18));

        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));



        Color hoverBg = bg.darker();

        btn.addMouseListener(new MouseAdapter() {

            @Override

            public void mouseEntered(MouseEvent e) {

                btn.setBackground(hoverBg);

            }



            @Override

            public void mouseExited(MouseEvent e) {

                btn.setBackground(bg);

            }

        });

        return btn;

    }



    private void styleComboBox(JComboBox<String> box) {

        box.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        box.setBackground(Color.WHITE);

    }



    private void styleTable(JTable table) {

        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        table.setRowHeight(28);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        table.getTableHeader().setBackground(new Color(233, 236, 239));

        table.getTableHeader().setForeground(TEXT_DARK);

        table.setGridColor(new Color(233, 236, 239));

    }



    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

        } catch (Exception ignored) {

        }

        SwingUtilities.invokeLater(() -> new TennisBookingApp().setVisible(true));

    }

}