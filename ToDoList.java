import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoList extends JFrame implements ActionListener {

    private JTextField taskField;
    private JButton addButton, deleteButton, completeButton, clearButton;
    private DefaultListModel<String> taskModel;
    private JList<String> taskList;

    public ToDoList() {
        setTitle("To-Do List Application");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("MY TO-DO LIST", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        taskModel = new DefaultListModel<>();
        taskList = new JList<>(taskModel);
        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        add(new JScrollPane(taskList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));

        taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 16));
        bottomPanel.add(taskField);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");
        completeButton = new JButton("Complete");
        clearButton = new JButton("Clear All");

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(buttonPanel);
        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        completeButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                taskModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a task!");
            }

        } else if (e.getSource() == deleteButton) {
            int index = taskList.getSelectedIndex();

            if (index != -1) {
                taskModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a task to delete!");
            }

        } else if (e.getSource() == completeButton) {
            int index = taskList.getSelectedIndex();

            if (index != -1) {
                String task = taskModel.get(index);

                if (!task.startsWith("[Completed]")) {
                    taskModel.set(index, "[Completed] " + task);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a task!");
            }

        } else if (e.getSource() == clearButton) {
            taskModel.clear();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoList::new);
    }
}
