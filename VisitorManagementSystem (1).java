import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class VisitorManagementSystem extends JFrame {

    // Colors
    private static final Color PRIMARY   = new Color(25, 118, 210);
    private static final Color ACCENT    = new Color(0, 200, 83);
    private static final Color BG        = new Color(245, 247, 250);
    private static final Color CARD_BG   = Color.WHITE;
    private static final Color TEXT_DARK = new Color(30, 30, 50);
    private static final Color TEXT_GREY = new Color(120, 130, 150);
    private static final Color DANGER    = new Color(211, 47, 47);

    // Table model
    private DefaultTableModel tableModel;
    private JTable visitorTable;
    private ArrayList<String[]> visitors = new ArrayList<>();

    // Form fields
    private JTextField nameField, hostField, purposeField, phoneField;
    private JLabel totalLabel, checkedInLabel, checkedOutLabel;

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd MMM yyyy  HH:mm");

    public VisitorManagementSystem() {
        setTitle("Visitor Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 680);
        setMinimumSize(new Dimension(900, 580));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildBody(),   BorderLayout.CENTER);

        setVisible(true);
    }

    // ── Header ────────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("🏢  Visitor Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Track and manage all visitors efficiently");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(255, 255, 255, 180));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(title);
        left.add(sub);

        header.add(left, BorderLayout.WEST);

        // Clock label
        JLabel clock = new JLabel();
        clock.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        clock.setForeground(new Color(255, 255, 255, 200));
        header.add(clock, BorderLayout.EAST);

        Timer t = new Timer(1000, e ->
            clock.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy   HH:mm:ss")))
        );
        t.setInitialDelay(0);
        t.start();

        return header;
    }

    // ── Body ──────────────────────────────────────────────────────────────────
    private JSplitPane buildBody() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buildLeftPanel(), buildRightPanel());
        split.setDividerLocation(340);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(BG);
        return split;
    }

    // ── Left: form + stats ────────────────────────────────────────────────────
    private JPanel buildLeftPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 8));

        panel.add(buildStatsCard());
        panel.add(Box.createVerticalStrut(14));
        panel.add(buildFormCard());

        return panel;
    }

    private JPanel buildStatsCard() {
        JPanel card = card();
        card.setLayout(new GridLayout(1, 3, 10, 0));
        card.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        totalLabel      = statWidget("0", "Total",      PRIMARY);
        checkedInLabel  = statWidget("0", "Checked In", ACCENT);
        checkedOutLabel = statWidget("0", "Checked Out",TEXT_GREY);

        card.add(totalLabel.getParent());
        card.add(checkedInLabel.getParent());
        card.add(checkedOutLabel.getParent());
        return card;
    }

    /** Creates a small stat tile and returns the number label for later updates. */
    private JLabel statWidget(String value, String label, Color color) {
        JPanel tile = new JPanel();
        tile.setOpaque(false);
        tile.setLayout(new BoxLayout(tile, BoxLayout.Y_AXIS));

        JLabel num = new JLabel(value, SwingConstants.CENTER);
        num.setFont(new Font("Segoe UI", Font.BOLD, 28));
        num.setForeground(color);
        num.setAlignmentX(CENTER_ALIGNMENT);

        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(TEXT_GREY);
        lbl.setAlignmentX(CENTER_ALIGNMENT);

        tile.add(num);
        tile.add(lbl);
        return num;
    }

    private JPanel buildFormCard() {
        JPanel card = card();
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Register New Visitor");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        heading.setForeground(TEXT_DARK);
        heading.setAlignmentX(LEFT_ALIGNMENT);
        card.add(heading);
        card.add(Box.createVerticalStrut(14));

        nameField    = formField(card, "Visitor Name *");
        hostField    = formField(card, "Host / Department *");
        purposeField = formField(card, "Purpose of Visit *");
        phoneField   = formField(card, "Phone Number");

        card.add(Box.createVerticalStrut(14));

        JButton addBtn = primaryButton("✚  Check In Visitor", PRIMARY);
        addBtn.setAlignmentX(LEFT_ALIGNMENT);
        addBtn.addActionListener(e -> checkInVisitor());
        card.add(addBtn);

        return card;
    }

    private JTextField formField(JPanel parent, String placeholder) {
        JLabel lbl = new JLabel(placeholder);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lbl.setForeground(TEXT_GREY);
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        parent.add(lbl);
        parent.add(Box.createVerticalStrut(3));

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setAlignmentX(LEFT_ALIGNMENT);
        parent.add(field);
        parent.add(Box.createVerticalStrut(10));
        return field;
    }

    // ── Right: table ──────────────────────────────────────────────────────────
    private JPanel buildRightPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 8, 16, 16));

        // Toolbar
        JPanel toolbar = new JPanel(new BorderLayout(8, 0));
        toolbar.setOpaque(false);

        JTextField search = new JTextField();
        search.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        search.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 225)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        search.putClientProperty("JTextField.placeholderText", "Search visitors...");

        JButton checkOutBtn = primaryButton("↩  Check Out", DANGER);
        JButton clearBtn    = primaryButton("🗑  Remove",   new Color(80, 90, 110));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(checkOutBtn);
        btnPanel.add(clearBtn);

        toolbar.add(search,   BorderLayout.CENTER);
        toolbar.add(btnPanel, BorderLayout.EAST);

        panel.add(toolbar, BorderLayout.NORTH);

        // Table
        String[] cols = {"#", "Name", "Host / Dept", "Purpose", "Phone", "Check-In Time", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        visitorTable = new JTable(tableModel);
        styleTable(visitorTable);

        // Search filter
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        visitorTable.setRowSorter(sorter);
        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            void filter() {
                String txt = search.getText().trim();
                sorter.setRowFilter(txt.isEmpty() ? null : RowFilter.regexFilter("(?i)" + txt));
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }
        });

        JScrollPane scroll = new JScrollPane(visitorTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235)));
        scroll.getViewport().setBackground(CARD_BG);
        panel.add(scroll, BorderLayout.CENTER);

        // Buttons
        checkOutBtn.addActionListener(e -> checkOut());
        clearBtn.addActionListener(e -> removeVisitor());

        return panel;
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    private void checkInVisitor() {
        String name    = nameField.getText().trim();
        String host    = hostField.getText().trim();
        String purpose = purposeField.getText().trim();
        String phone   = phoneField.getText().trim();

        if (name.isEmpty() || host.isEmpty() || purpose.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all required fields (*).",
                    "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = visitors.size() + 1;
        String time = LocalDateTime.now().format(FMT);
        String[] row = {String.valueOf(id), name, host, purpose,
                        phone.isEmpty() ? "—" : phone, time, "Checked In"};
        visitors.add(row);
        tableModel.addRow(row);

        clearForm();
        updateStats();
    }

    private void checkOut() {
        int row = visitorTable.getSelectedRow();
        if (row < 0) { warn("Select a visitor to check out."); return; }
        int modelRow = visitorTable.convertRowIndexToModel(row);
        String status = (String) tableModel.getValueAt(modelRow, 6);
        if ("Checked Out".equals(status)) { warn("This visitor has already checked out."); return; }
        tableModel.setValueAt("Checked Out", modelRow, 6);
        visitors.get(modelRow)[6] = "Checked Out";
        updateStats();
    }

    private void removeVisitor() {
        int row = visitorTable.getSelectedRow();
        if (row < 0) { warn("Select a visitor to remove."); return; }
        int modelRow = visitorTable.convertRowIndexToModel(row);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Remove visitor \"" + tableModel.getValueAt(modelRow, 1) + "\"?",
                "Confirm Remove", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            visitors.remove(modelRow);
            tableModel.removeRow(modelRow);
            updateStats();
        }
    }

    private void clearForm() {
        nameField.setText("");
        hostField.setText("");
        purposeField.setText("");
        phoneField.setText("");
        nameField.requestFocus();
    }

    private void updateStats() {
        long total = tableModel.getRowCount();
        long in = 0, out = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String s = (String) tableModel.getValueAt(i, 6);
            if ("Checked In".equals(s)) in++;
            else out++;
        }
        totalLabel.setText(String.valueOf(total));
        checkedInLabel.setText(String.valueOf(in));
        checkedOutLabel.setText(String.valueOf(out));
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(CARD_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)));
        p.setAlignmentX(LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        return p;
    }

    private JButton primaryButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btn.setOpaque(true);
        return btn;
    }

    private void styleTable(JTable t) {
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setRowHeight(32);
        t.setGridColor(new Color(235, 238, 245));
        t.setShowVerticalLines(false);
        t.setSelectionBackground(new Color(25, 118, 210, 40));
        t.setSelectionForeground(TEXT_DARK);
        t.setBackground(CARD_BG);

        JTableHeader header = t.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(240, 243, 250));
        header.setForeground(TEXT_GREY);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 225, 235)));

        // Status column renderer
        t.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val,
                    boolean sel, boolean foc, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(tbl, val, sel, foc, row, col);
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                if ("Checked In".equals(val)) {
                    lbl.setForeground(ACCENT);
                    lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
                } else {
                    lbl.setForeground(TEXT_GREY);
                    lbl.setFont(lbl.getFont().deriveFont(Font.PLAIN));
                }
                return lbl;
            }
        });

        // Column widths
        int[] widths = {35, 140, 130, 130, 100, 150, 90};
        for (int i = 0; i < widths.length; i++)
            t.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Notice", JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Main ──────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(VisitorManagementSystem::new);
    }
}
