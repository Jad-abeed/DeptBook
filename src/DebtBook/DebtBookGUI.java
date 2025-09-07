package DebtBook;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class DebtBookGUI extends JFrame {

    private final DepBook book = new DepBook();

    private JTextField tfName;
    private JTextField tfAmount;
    private JTextField tfDate;
    private JTextArea  taNote;
    private JTable table;
    private DefaultTableModel model;

    public DebtBookGUI() {
        super("📘 دفتر الدَّين - DebtBook");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        // خطوط أوضح
        UIManager.put("Label.font", new Font("Tahoma", Font.PLAIN, 14));
        UIManager.put("Button.font", new Font("Tahoma", Font.BOLD, 14));
        UIManager.put("TextField.font", new Font("Tahoma", Font.PLAIN, 14));
        UIManager.put("TextArea.font", new Font("Tahoma", Font.PLAIN, 14));
        UIManager.put("Table.font", new Font("Tahoma", Font.PLAIN, 13));
        UIManager.put("TableHeader.font", new Font("Tahoma", Font.BOLD, 13));

        // لوحة الإدخال
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("إدخال بيانات الدَّين"));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6,6,6,6);
        gc.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        tfName   = new JTextField();
        tfAmount = new JTextField();
        tfDate   = new JTextField();
        taNote   = new JTextArea(4, 20);
        taNote.setLineWrap(true);
        taNote.setWrapStyleWord(true);

        // الليبل على يمين الصندوق: نضع الصندوق في العمود 0 والليبل في العمود 1
        JLabel lblName   = new JLabel("الاسم:");
        JLabel lblAmount = new JLabel("المبلغ:");
        JLabel lblDate   = new JLabel("التاريخ:");
        JLabel lblNote   = new JLabel("ملاحظات:");

        // الاسم
        gc.gridx = 0; gc.gridy = row; inputPanel.add(tfName, gc);
        gc.gridx = 1; gc.gridy = row++; inputPanel.add(lblName, gc);

        // المبلغ
        gc.gridx = 0; gc.gridy = row; inputPanel.add(tfAmount, gc);
        gc.gridx = 1; gc.gridy = row++; inputPanel.add(lblAmount, gc);

        // التاريخ
        gc.gridx = 0; gc.gridy = row; inputPanel.add(tfDate, gc);
        gc.gridx = 1; gc.gridy = row++; inputPanel.add(lblDate, gc);

        // الملاحظات
        gc.gridx = 0; gc.gridy = row;
        inputPanel.add(new JScrollPane(taNote,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER), gc);
        gc.gridx = 1; gc.gridy = row++;
        inputPanel.add(lblNote, gc);

        // أزرار
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton btnAdd    = new JButton("➕ إضافة دين");
        JButton btnShow   = new JButton("📄 عرض الكل");
        JButton btnDelete = new JButton("🗑️ حذف بالاسم");
        JButton btnClear  = new JButton("♻️ تفريغ الحقول");

        buttonsPanel.add(btnAdd);
        buttonsPanel.add(btnShow);
        buttonsPanel.add(btnDelete);
        buttonsPanel.add(btnClear);

        // جدول
        model = new DefaultTableModel(new Object[]{"الاسم", "المبلغ", "التاريخ", "الملاحظات"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("الديون المسجَّلة"));

        JPanel top = new JPanel(new BorderLayout());
        top.add(inputPanel, BorderLayout.CENTER);
        top.add(buttonsPanel, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);

        // قائمة
        JMenuBar menuBar = new JMenuBar();
        JMenu mFile = new JMenu("ملف");
        JMenuItem miExit = new JMenuItem("خروج");
        miExit.addActionListener(e -> dispose());
        mFile.add(miExit);
        menuBar.add(mFile);
        setJMenuBar(menuBar);

        // أحداث
        btnAdd.addActionListener(e -> onAdd());
        btnShow.addActionListener(e -> refreshTable());
        btnDelete.addActionListener(e -> onDelete());
        btnClear.addActionListener(e -> clearInputs());
    }

    private void onAdd() {
        String name  = tfName.getText().trim();
        String amt   = tfAmount.getText().trim();
        String date  = tfDate.getText().trim();
        String note  = taNote.getText().trim();

        if (name.isEmpty()) {
            showWarn("الاسم مطلوب.");
            tfName.requestFocus();
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amt);
        } catch (Exception ex) {
            showWarn("الرجاء إدخال مبلغ صحيح (رقم).");
            tfAmount.requestFocus();
            return;
        }

        Dept d = new Dept(name, amount, date, note);
        book.addDebtor(d);
        showInfo("تمت إضافة الدين بنجاح ✅");
        clearInputs();
        refreshTable();
    }

    private void onDelete() {
        String name = JOptionPane.showInputDialog(this, "أدخل الاسم لحذف دينه:", "حذف", JOptionPane.QUESTION_MESSAGE);
        if (name == null) return;
        if (name.trim().isEmpty()) {
            showWarn("الاسم لا يجب أن يكون فارغًا.");
            return;
        }
        book.removeDept(name.trim());
        refreshTable();
    }

    private void clearInputs() {
        tfName.setText("");
        tfAmount.setText("");
        tfDate.setText("");
        taNote.setText("");
        tfName.requestFocus();
    }

    private void refreshTable() {
        model.setRowCount(0);
        ArrayList<Dept> all = book.getAll();
        for (Dept d : all) {
            model.addRow(new Object[]{ d.GetName(), d.GetAmount(), d.GetDate(), d.GetNote() });
        }
    }

    private void showWarn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "تنبيه", JOptionPane.WARNING_MESSAGE);
    }
    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "معلومة", JOptionPane.INFORMATION_MESSAGE);
    }
}
