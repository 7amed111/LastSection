import javax.swing.*;
import javax.swing.border.CompoundBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addStudent extends JDialog {
    private Student student;
    public addStudent() {
        setLayout(new BorderLayout(0,10));

        JPanel content =  new JPanel(new GridLayout(0,2,0,10));
        content.setBorder(new CompoundBorder(
                BorderFactory.createLineBorder( Color.WHITE),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));
        content.setBackground(Color.WHITE);

        JLabel idLabel = new JLabel("Student ID");
        JLabel nameLabel = new JLabel("Student Name");
        JLabel ageLabel = new JLabel("Student Age");
        JLabel emailLabel = new JLabel("Student Email");
        JLabel phoneLabel = new JLabel("Student Phone");

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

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

        add(content,BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel();
        JButton buttonOK = new JButton("Add Student");
        buttonOK.setBackground(new Color(29,196,57));
        buttonOK.setForeground(Color.WHITE);

        JButton buttonCancel = new JButton("Cancel");
        buttonCancel.setBackground(Color.red);
        buttonCancel.setForeground(Color.white);

        buttonOK.addActionListener(e -> {

            student = new Student();

            student.setId(idField.getText());
            student.setName(nameField.getText());
            student.setAge(ageField.getText());
            student.setEmail(emailField.getText());
            student.setPhone(phoneField.getText());

            JOptionPane.showMessageDialog(this, "Student Added Successfully");

            dispose();
        });
        buttonCancel.addActionListener(e->{
            dispose();
        });


        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.add(buttonOK);
        buttonPanel.add(buttonCancel);

        add(buttonPanel,BorderLayout.CENTER);
        setTitle("Add Student");
        setSize(400,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setModal(true);
    }
    public Student getStudent() {
        return student;
    }
}
