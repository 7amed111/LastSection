import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;


    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {
                "ID",
                "Name",
                "Age",
                "Email",
                "Phone"
        };


        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});
        model.addRow(new Object[]{"1", "Abdallah", "23", "asdad@gmail.com", "12456789"});


        addNewButton.addActionListener(e -> {
            addStudent dialog = new addStudent();
            dialog.setVisible(true);
            Student student = dialog.getStudent();
            if (student != null) {
                model.addRow(new Object[]{
                        student.getId(),
                        student.getName(),
                        student.getAge(),
                        student.getEmail(),
                        student.getPhone()
                });
            }
        });


        editButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please Select a Student First!");
                return;
            }
            Student student = new Student();
            student.setId(model.getValueAt(selectedRow, 0).toString());
            student.setName(model.getValueAt(selectedRow, 1).toString());
            student.setAge(model.getValueAt(selectedRow, 2).toString());
            student.setEmail(model.getValueAt(selectedRow, 3).toString());
            student.setPhone(model.getValueAt(selectedRow, 4).toString());

            editStudent dialog = new editStudent(student);
            dialog.setVisible(true);
            Student updatedStudent = dialog.getStudent();

            model.setValueAt(updatedStudent.getName(), selectedRow, 1);
            model.setValueAt(updatedStudent.getAge(), selectedRow, 2);
            model.setValueAt(updatedStudent.getEmail(), selectedRow, 3);
            model.setValueAt(updatedStudent.getPhone(), selectedRow, 4);

        });

        deleteButton.addActionListener(e -> {
            int selectedRow = studentTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please Select a Student First!");
                return;
            }
            String studentName = model.getValueAt(selectedRow, 1).toString();
            deleteStudent dialog = new deleteStudent(studentName);
            dialog.setVisible(true);
            if (dialog.isDeleted()) {
                model.removeRow(selectedRow);
            }
        });



        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

    }
}
