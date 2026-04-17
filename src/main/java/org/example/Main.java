package org.example;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Main {

    private JPanel taskContainer;
    private ArrayList<TaskPanel> tasks = new ArrayList<>();
    private ArrayList<TaskPanel> trash = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createUI());
    }

    public void createUI() {
        JFrame frame = new JFrame("To-Do");
        frame.setSize(400, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

//верхняя панель
        JPanel header = new JPanel();
        header.setBackground(new Color(128, 0, 128));
        header.setPreferredSize(new Dimension(400, 80));
        header.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel title = new JLabel("Разработка");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        header.add(title);

        // Контейнер задач
        taskContainer = new JPanel();
        taskContainer.setLayout(new BoxLayout(taskContainer, BoxLayout.Y_AXIS));
        taskContainer.setBackground(new Color(240, 240, 240));

        JScrollPane scrollPane = new JScrollPane(taskContainer);
        scrollPane.setBorder(null);

        // Кнопки
        JPanel bottom = new JPanel();

        JButton addBtn = new JButton("➕");
        JButton trashBtn = new JButton("🗑");

        bottom.add(addBtn);
        bottom.add(trashBtn);

        // Стартовые задачи
        addTask("Иностранная версия сайта");
        addTask("Найм сотрудников");
        addTask("Реализация модуля \"документы\"");
        addTask("Корпоратив");
        addTask("План работ - январь");

        // Добавление задачи
        addBtn.addActionListener(e -> {
            String text = JOptionPane.showInputDialog("Введите задачу:");
            if (text != null && !text.trim().isEmpty()) {
                addTask(text);
            }
        });

        // Открытие корзины
        trashBtn.addActionListener(e -> openTrash());

        frame.add(header, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottom, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void addTask(String text) {
        TaskPanel task = new TaskPanel(text);
        tasks.add(task);
        taskContainer.add(task);
        taskContainer.revalidate();
    }

    private void openTrash() {
        JFrame trashFrame = new JFrame("Корзина");
        trashFrame.setSize(300, 500);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        for (TaskPanel t : trash) {
            panel.add(new JLabel(t.getText()));
        }

        trashFrame.add(new JScrollPane(panel));
        trashFrame.setVisible(true);
    }

    // Класс карточки задачи
    class TaskPanel extends JPanel {
        private boolean done = false;
        private JLabel label;

        public TaskPanel(String text) {
            setLayout(new BorderLayout());
            setMaximumSize(new Dimension(350, 60));
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            label = new JLabel(text);
            label.setFont(new Font("Arial", Font.PLAIN, 14));

            JButton doneBtn = new JButton("⬜");
            JButton deleteBtn = new JButton("🗑");

            JPanel right = new JPanel();
            right.add(doneBtn);
            right.add(deleteBtn);

            add(label, BorderLayout.CENTER);
            add(right, BorderLayout.EAST);

            // ✔ Выполнено
            doneBtn.addActionListener(e -> {
                done = !done;
                if (done) {
                    doneBtn.setText("✅");
                    label.setForeground(Color.GRAY);
                } else {
                    doneBtn.setText("⬜");
                    label.setForeground(Color.BLACK);
                }
            });

            // 🗑 Удаление
            deleteBtn.addActionListener(e -> {
                taskContainer.remove(this);
                tasks.remove(this);
                trash.add(this);
                taskContainer.revalidate();
                taskContainer.repaint();
            });
        }

        public String getText() {
            return label.getText();
        }
    }
}