import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class SmartDiningReservationSystem extends JFrame {
    private JTextField studentIdField;
    private JTextField studentNameField;
    private JComboBox<String> menuComboBox;
    private JComboBox<String> tableComboBox;
    private JTable reservationTable;
    private DefaultTableModel tableModel;
    private JButton reserveButton;

    public SmartDiningReservationSystem() {
        setTitle("Smart Dining & Reservation System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with background color
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(220, 235, 250)); // soft sky blue
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBackground(new Color(240, 248, 255)); // AliceBlue
        inputPanel.setBorder(new TitledBorder(
                new LineBorder(new Color(30, 144, 255), 3, true), // DodgerBlue border
                "Reservation Form",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(25, 25, 112) // MidnightBlue text
        ));

        // Student ID
        inputPanel.add(new JLabel("Student ID:"));
        studentIdField = new JTextField();
        inputPanel.add(studentIdField);

        // Student Name
        inputPanel.add(new JLabel("Student Name:"));
        studentNameField = new JTextField();
        inputPanel.add(studentNameField);

        // Menu Selection
        inputPanel.add(new JLabel("Select Meal:"));
        String[] meals = {"Pizza", "Burger", "Pasta", "Salad", "Sandwich"};
        menuComboBox = new JComboBox<>(meals);
        inputPanel.add(menuComboBox);

        // Table Selection
        inputPanel.add(new JLabel("Select Table:"));
        String[] tables = {"Table 1", "Table 2", "Table 3", "Table 4", "Table 5"};
        tableComboBox = new JComboBox<>(tables);
        inputPanel.add(tableComboBox);

        // Reserve Button
        reserveButton = new JButton("Reserve");
        reserveButton.setBackground(new Color(65, 105, 225)); // RoyalBlue
        reserveButton.setForeground(Color.WHITE);
        reserveButton.setFont(new Font("Arial", Font.BOLD, 14));
        inputPanel.add(reserveButton);

        // Reservation Table
        String[] columnNames = {"Student ID", "Student Name", "Meal", "Table"};
        tableModel = new DefaultTableModel(columnNames, 0);
        reservationTable = new JTable(tableModel);
        reservationTable.setFillsViewportHeight(true);
        reservationTable.setRowHeight(25);
        reservationTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        reservationTable.setBorder(new LineBorder(new Color(70, 130, 180), 2)); // SteelBlue border

        JScrollPane scrollPane = new JScrollPane(reservationTable);
        scrollPane.setBorder(new TitledBorder(
                new LineBorder(new Color(0, 128, 128), 3, true), // Teal border
                "Reservation Details",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(0, 100, 0) // DarkGreen text
        ));

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);


        // Action Listener
        reserveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String studentId = studentIdField.getText().trim();
                String studentName = studentNameField.getText().trim();
                String meal = (String) menuComboBox.getSelectedItem();
                String table = (String) tableComboBox.getSelectedItem();

                if (studentId.isEmpty() || studentName.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter both Student ID and Name.");
                    return;
                }

                tableModel.addRow(new Object[]{studentId, studentName, meal, table});

                studentIdField.setText("");
                studentNameField.setText("");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SmartDiningReservationSystem().setVisible(true);
        });
    }
}
