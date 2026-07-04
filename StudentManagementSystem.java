import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementSystem extends JFrame implements ActionListener {

    JTextField idField, nameField, branchField, searchField;
    JButton addBtn, deleteBtn, updateBtn, searchBtn, clearBtn;
    JTable table;
    DefaultTableModel model;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(900, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(280, 10, 350, 30);
        add(title);

        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setBounds(50, 70, 100, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 70, 150, 25);
        add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 110, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 110, 150, 25);
        add(nameField);

        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(50, 150, 100, 25);
        add(branchLabel);

        branchField = new JTextField();
        branchField.setBounds(150, 150, 150, 25);
        add(branchField);

        addBtn = new JButton("Add");
        addBtn.setBounds(50, 200, 100, 30);
        addBtn.addActionListener(this);
        add(addBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(170, 200, 100, 30);
        updateBtn.addActionListener(this);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(290, 200, 100, 30);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(410, 200, 100, 30);
        clearBtn.addActionListener(this);
        add(clearBtn);

        JLabel searchLabel = new JLabel("Search by ID:");
        searchLabel.setBounds(550, 70, 100, 25);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setBounds(650, 70, 120, 25);
        add(searchField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(780, 70, 90, 25);
        searchBtn.addActionListener(this);
        add(searchBtn);

        String[] columns = {"ID", "Name", "Branch"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 260, 800, 180);
        add(pane);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            String id = idField.getText();
            String name = nameField.getText();
            String branch = branchField.getText();

            if (id.isEmpty() || name.isEmpty() || branch.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            model.addRow(new Object[]{id, name, branch});
            clearFields();
        }

        if (e.getSource() == deleteBtn) {
            int row = table.getSelectedRow();

            if (row >= 0) {
                model.removeRow(row);
            } else {
                JOptionPane.showMessageDialog(this, "Select row to delete!");
            }
        }

        if (e.getSource() == updateBtn) {
            int row = table.getSelectedRow();

            if (row >= 0) {
                model.setValueAt(idField.getText(), row, 0);
                model.setValueAt(nameField.getText(), row, 1);
                model.setValueAt(branchField.getText(), row, 2);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Select row to update!");
            }
        }

        if (e.getSource() == searchBtn) {
            String searchId = searchField.getText();
            boolean found = false;

            for (int i = 0; i < model.getRowCount(); i++) {
                String id = model.getValueAt(i, 0).toString();

                if (id.equals(searchId)) {
                    table.setRowSelectionInterval(i, i);
                    JOptionPane.showMessageDialog(this, "Student Found!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "Student Not Found!");
            }
        }

        if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    public void clearFields() {
        idField.setText("");
        nameField.setText("");
        branchField.setText("");
        searchField.setText("");
    }

    public static void main(String[] args) {
        new StudentManagementSystem();
    }
}