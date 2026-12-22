
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import java.awt.*;

public class editStudent extends JDialog {

    private Student student;

    public editStudent(Student student) {

        this.student = student;

        setModal(true);
        setLayout(new BorderLayout(0, 10));

        JPanel content = new JPanel(new GridLayout(0, 2, 0, 10));

        content.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        content.setBackground(Color.WHITE);

        JLabel idLabel = new JLabel("Student ID");
        JLabel nameLabel = new JLabel("Student Name");
        JLabel ageLabel = new JLabel("Student Age");
        JLabel emailLabel = new JLabel("Student Email");
        JLabel phoneLabel = new JLabel("Student Phone");

        JTextField idField = new JTextField(student.getId());
        JTextField nameField = new JTextField(student.getName());
        JTextField ageField = new JTextField(student.getAge());
        JTextField emailField = new JTextField(student.getEmail());
        JTextField phoneField = new JTextField(student.getPhone());


        idField.setEditable(false);

        content.add(idLabel);
        content.add(idField);

        content.add(nameLabel);
        content.add(nameField);

        content.add(ageLabel);
        content.add(ageField);

        content.add(emailLabel);
        content.add(emailField);

        content.add(phoneLabel);
        content.add(phoneField);

        add(content, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        JButton buttonUpdate = new JButton("Update Student");
        buttonUpdate.setBackground(new Color(29, 196, 57));
        buttonUpdate.setForeground(Color.WHITE);

        JButton buttonCancel = new JButton("Cancel");
        buttonCancel.setBackground(Color.RED);
        buttonCancel.setForeground(Color.WHITE);

        buttonUpdate.addActionListener(e -> {

            student.setName(nameField.getText());
            student.setAge(ageField.getText());
            student.setEmail(emailField.getText());
            student.setPhone(phoneField.getText());

            JOptionPane.showMessageDialog(this, "Student Updated Successfully");

            dispose();
        });

        buttonCancel.addActionListener(e -> {
            dispose();
        });

        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.add(buttonUpdate);
        buttonPanel.add(buttonCancel);

        add(buttonPanel, BorderLayout.CENTER);

        setTitle("Edit Student");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public Student getStudent() {
        return student;
    }
}
