package hotelmanagementsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HotelGUI extends JFrame {

    private JButton btnCheckIn, btnCheckOut, btnShowRooms, btnLang;
    private JLabel lblTitle, lblWelcome;
    private HotelSystem hotelSystem;
    private boolean isArabic = true; // جعلنا العربية افتراضية بناءً على طلبك

    // ألوان الواجهة الراقية
    private final Color DARK_BG = new Color(20, 23, 26);
    private final Color ACCENT_GOLD = new Color(193, 161, 97);
    private final Color TEXT_WHITE = new Color(248, 249, 250);

    public HotelGUI() {
        hotelSystem = new HotelSystem();
        setupUI();
    }

    private void setupUI() {
        setTitle("GRAND TECH HOTEL - LOGIN SYSTEM");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(DARK_BG);
        setLayout(new BorderLayout(20, 20));

        // 1. Header: الترحيب واسم الفندق
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(DARK_BG);
        headerPanel.setBorder(new EmptyBorder(40, 0, 20, 0));

        lblTitle = new JLabel("LOGIN", JLabel.CENTER);
        lblTitle.setForeground(ACCENT_GOLD);
        lblTitle.setFont(new Font("Serif", Font.BOLD, 40));

        lblWelcome = new JLabel("Welcome to Grand Tech Hotel | مرحباً بكم في فندق جراند تيك", JLabel.CENTER);
        lblWelcome.setForeground(Color.LIGHT_GRAY);
        lblWelcome.setFont(new Font("SansSerif", Font.ITALIC, 16));

        headerPanel.add(lblTitle);
        headerPanel.add(lblWelcome);
        add(headerPanel, BorderLayout.NORTH);

        // 2. Center: الأزرار
        JPanel panelButtons = new JPanel(new GridLayout(4, 1, 25, 25));
        panelButtons.setBackground(DARK_BG);
        panelButtons.setBorder(new EmptyBorder(20, 200, 50, 200));

        btnShowRooms = createElegantButton("View Rooms | عرض الغرف");
        btnCheckIn = createElegantButton("Check-In | تسجيل دخول");
        btnCheckOut = createElegantButton("Check-Out | تسجيل خروج");
        btnLang = createElegantButton("English / العربية");

        panelButtons.add(btnShowRooms);
        panelButtons.add(btnCheckIn);
        panelButtons.add(btnCheckOut);
        panelButtons.add(btnLang);
        add(panelButtons, BorderLayout.CENTER);

        // Events
        btnShowRooms.addActionListener(e -> showStyledMessage(hotelSystem.getAllRoomsStatus(isArabic), isArabic ? "حالة الغرف" : "Room Status"));
        btnCheckIn.addActionListener(e -> showCheckInForm());
        btnCheckOut.addActionListener(e -> performCheckOut());
        btnLang.addActionListener(e -> toggleLanguage());

        setLocationRelativeTo(null);
    }

    private JButton createElegantButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setBackground(ACCENT_GOLD);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // دالة الأرشفة (قاعدة البيانات البسيطة)
    private void logData(String fileName, String data) {
        try ( FileWriter fw = new FileWriter(fileName, true);  PrintWriter out = new PrintWriter(fw)) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            out.println("[" + now.format(formatter) + "] " + data);
            out.println("-------------------------------------------");
        } catch (IOException e) {
            System.err.println("Error saving to file: " + e.getMessage());
        }
    }

    private void showCheckInForm() {
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBackground(DARK_BG);
        JTextField nameF = createStyledField();
        JTextField phoneF = createStyledField();
        JTextField idF = createStyledField();
        JTextField passF = createStyledField();
        JTextField roomF = createStyledField();

        addFormField(form, isArabic ? "الاسم:" : "Name:", nameF);
        addFormField(form, isArabic ? "الهاتف:" : "Phone:", phoneF);
        addFormField(form, isArabic ? "رقم البطاقة:" : "ID:", idF);
        addFormField(form, isArabic ? "رقم الجواز:" : "Passport:", passF);
        addFormField(form, isArabic ? "رقم الغرفة:" : "Room:", roomF);

        int result = JOptionPane.showConfirmDialog(this, form, isArabic ? "تسجيل دخول" : "Check-In", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                int rNum = Integer.parseInt(roomF.getText());
                Guest g = new Guest(nameF.getText(), phoneF.getText(), "", idF.getText(), passF.getText());
                if (hotelSystem.reserveRoom(rNum, g)) {
                    showStyledMessage(isArabic ? "تم التسجيل بنجاح" : "Registered Successfully", "Success");
                    // حفظ في ملف "قاعدة بيانات الدخول"
                    logData("Admin_CheckIn_Database.txt", "IN: Room " + rNum + " | " + g.toString());
                } else {
                    showStyledMessage(isArabic ? "الغرفة محجوزة" : "Room Occupied", "Alert");
                }
            } catch (Exception ex) {
                showStyledMessage("Data Error", "Error");
            }
        }
    }

    private void performCheckOut() {
        String rStr = JOptionPane.showInputDialog(this, isArabic ? "رقم الغرفة:" : "Room Number:");
        if (rStr != null && !rStr.isEmpty()) {
            try {
                int rNum = Integer.parseInt(rStr);
                Guest g = hotelSystem.checkoutRoom(rNum);
                if (g != null) {
                    showStyledMessage(isArabic ? "تم تسجيل الخروج" : "Checked Out", "Success");
                    // حفظ في ملف "قاعدة بيانات الخروج"
                    logData("Admin_CheckOut_Database.txt", "OUT: Room " + rNum + " | " + g.toString());
                }
            } catch (Exception ex) {
            }
        }
    }

    private void showStyledMessage(String m, String t) {
        UIManager.put("OptionPane.background", DARK_BG);
        UIManager.put("Panel.background", DARK_BG);
        UIManager.put("OptionPane.messageForeground", TEXT_WHITE);
        JOptionPane.showMessageDialog(this, m, t, JOptionPane.PLAIN_MESSAGE);
    }

    private void addFormField(JPanel p, String l, JTextField f) {
        JLabel label = new JLabel(l);
        label.setForeground(ACCENT_GOLD);
        p.add(label);
        p.add(f);
    }

    private JTextField createStyledField() {
        JTextField f = new JTextField();
        f.setBackground(new Color(45, 49, 54));
        f.setForeground(Color.WHITE);
        f.setBorder(BorderFactory.createLineBorder(ACCENT_GOLD));
        return f;
    }

    private void toggleLanguage() {
        isArabic = !isArabic;
        lblTitle.setText(isArabic ? "تسجيل دخول" : "LOGIN");
        btnLang.setText(isArabic ? "Switch to English" : "تبديل إلى العربية");
        // تحديث باقي النصوص...
    }
}
