import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EventManagementApp extends JFrame {

    private JTextField nameField, dateField, venueField;
    private JTextArea descArea;
    private JTable eventTable;
    private DefaultTableModel tableModel;

    public EventManagementApp() {
        setTitle("Event Manager");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen
        createUI();
    }

    private void createUI() {
        setLayout(new BorderLayout());

        // ---------- TITLE ----------
        JLabel titleLabel = new JLabel("Event Manager", JLabel.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 26));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // ---------- LEFT PANEL (Input Form + Buttons) ----------
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout(10, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Event Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(12);
        formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Date (MM/DD/YYYY):"), gbc);
        gbc.gridx = 1;
        dateField = new JTextField(12);
        formPanel.add(dateField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Venue:"), gbc);
        gbc.gridx = 1;
        venueField = new JTextField(12);
        formPanel.add(venueField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        descArea = new JTextArea(4, 12);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(descArea), gbc);

        leftPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("➕ Add Event");
        addButton.addActionListener(this::addEvent);
        JButton deleteButton = new JButton("🗑️ Delete Event");
        deleteButton.addActionListener(this::deleteEvent);
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------- RIGHT PANEL (Event Table) ----------
        tableModel = new DefaultTableModel(new String[]{"Name", "Date", "Venue", "Description"}, 0);
        eventTable = new JTable(tableModel);
        eventTable.setFillsViewportHeight(true);
        eventTable.setRowHeight(25);
        eventTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        JScrollPane tableScroll = new JScrollPane(eventTable);

        // ---------- SPLIT PANE ----------
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, tableScroll);
        splitPane.setResizeWeight(0.4); // 40% left panel, 60% right table
        splitPane.setDividerSize(5);
        add(splitPane, BorderLayout.CENTER);
    }

    // ---------- METHODS ----------
    private void addEvent(ActionEvent e) {
        String name = nameField.getText().trim();
        String date = dateField.getText().trim();
        String venue = venueField.getText().trim();
        String desc = descArea.getText().trim();

        if (name.isEmpty() || date.isEmpty() || venue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields.");
            return;
        }

        tableModel.addRow(new Object[]{name, date, venue, desc});

        // clear input
        nameField.setText("");
        dateField.setText("");
        venueField.setText("");
        descArea.setText("");
    }

    private void deleteEvent(ActionEvent e) {
        int selectedRow = eventTable.getSelectedRow();
        if (selectedRow != -1) {
            tableModel.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(this, "Please select an event to delete.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EventManagementApp().setVisible(true));
    }
}
