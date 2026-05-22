import javax.swing.*;
import java.awt.*;

public class ShoppingListApp extends JFrame {

    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;

    private DefaultListModel<String> listModel;

    public ShoppingListApp() {

        setTitle("Lista Zakupów");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();

        itemInput = new JTextField();

        addButton = new JButton("Dodaj");

        deleteButton = new JButton("Usuń zaznaczone");

        itemsList = new JList<>(listModel);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(itemInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        add(new JScrollPane(itemsList), BorderLayout.CENTER);

        add(deleteButton, BorderLayout.SOUTH);

        addButton.addActionListener(e -> {

            String text = itemInput.getText().trim();

            if (!text.isEmpty()) {

                listModel.addElement(text);

                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedIndex = itemsList.getSelectedIndex();

            if (selectedIndex != -1) {

                listModel.remove(selectedIndex);
            }
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ShoppingListApp().setVisible(true);
        });
    }
}