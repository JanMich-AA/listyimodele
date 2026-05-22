import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TodoListApp extends JFrame {

    private JTextField taskInput;
    private JButton addButton;
    private JButton deleteButton;
    private JLabel counterLabel;
    private JList<String> taskList;

    private DefaultListModel<String> listModel;

    public TodoListApp() {


        setTitle("Menedżer Zadań");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        setLayout(new BorderLayout());


        listModel = new DefaultListModel<>();


        JPanel topPanel = new JPanel(new BorderLayout());

        taskInput = new JTextField();

        addButton = new JButton("Dodaj");

        topPanel.add(taskInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);


        taskList = new JList<>(listModel);

        JScrollPane scrollPane = new JScrollPane(taskList);

        add(scrollPane, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new BorderLayout());

        counterLabel = new JLabel("Liczba zadań: 0");

        deleteButton = new JButton("Usuń zaznaczone");

        bottomPanel.add(counterLabel, BorderLayout.WEST);
        bottomPanel.add(deleteButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);


        addButton.addActionListener(e -> {

            String task = taskInput.getText().trim();


            if (task.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Treść zadania nie może być pusta!",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }


            listModel.addElement(task);


            taskInput.setText("");


            updateCounter();
        });


        deleteButton.addActionListener(e -> {

            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {

                listModel.remove(selectedIndex);

                updateCounter();
            }
        });


        taskList.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {

                    int index = taskList.locationToIndex(e.getPoint());

                    if (index != -1) {

                        listModel.remove(index);

                        updateCounter();
                    }
                }
            }
        });
    }


    private void updateCounter() {

        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new TodoListApp().setVisible(true);
        });
    }
}