
import javax.swing.*;
import java.awt.*;

public class deleteStudent extends JDialog {

    private boolean deleted = false;

    public deleteStudent(String studentName) {

        setModal(true);

        setLayout(new BorderLayout(10, 10));

        JLabel message = new JLabel(
                "Are you sure you want to delete " + studentName + "?",
                SwingConstants.CENTER
        );

        add(message, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton buttonYes = new JButton("Yes");
        JButton buttonNo = new JButton("No");

        buttonYes.addActionListener(e -> {

            deleted = true;

            JOptionPane.showMessageDialog(this, "Student Deleted Successfully");

            dispose();
        });

        buttonNo.addActionListener(e -> {
            dispose();
        });

        buttonPanel.add(buttonYes);
        buttonPanel.add(buttonNo);

        add(buttonPanel, BorderLayout.SOUTH);

        setTitle("Delete Student");
        setSize(350, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public boolean isDeleted() {
        return deleted;
    }
}
