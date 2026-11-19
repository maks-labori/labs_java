package org.example;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// Пояснение: для общего content был выбран менеджер BorderLayout,потому что он
// позволяет разбивать окно программы на зоны(север/юг/запад/восток)

// для toolbar был выбран менеджер FlowLayout,тк он позволяет размещать объекты друг за другом

// для форм в side был выбран GridLayout,тк он позволяет разбивать обэекты на сетку и в нашем
// случае это удобно(4 строки и 2 колонки)

// для кнопок внутри side был выбран BoxLayout,тк он позволяет выстраивать объекты в линию по вертикали

public class StaffWindow extends JFrame {
    private final String[] lst = {
            "Logitech — Мышь M330", "Samsung — SSD 980 500GB",
            "Logitech — Клавиатура K380", "Ugreen — Кабель USB-C 1 м",
            "LG — Монитор 24MP60", "Ugreen — Хаб USB 4 порта",
            "Kingston — Флешка DT50 64GB", "LG — Монитор 27QN880"
    };

    public StaffWindow() {
        setTitle("Cклад");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        buildUI();
        pack();
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        JPanel content = new JPanel(new BorderLayout(30, 30));
        content.setBorder(new EmptyBorder(15, 15, 15, 15));

        content.add(toolbar(), BorderLayout.NORTH);
        content.add(center(), BorderLayout.CENTER);
        content.add(side(), BorderLayout.EAST);
        content.add(status(), BorderLayout.SOUTH);

        setContentPane(content);
        System.out.println("Тарасенко Максим, группа 3825Б1ПРпп2");
        printTree(getContentPane(), 0);
    }

    private JPanel toolbar() {
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolPanel.add(new JButton("Принять"));
        toolPanel.add(new JButton("Списать"));
        toolPanel.add(new JButton("Обновить"));
        return toolPanel;
    }

    private JScrollPane center() {
        JList<String> list = new JList<>(lst);
        JScrollPane scroll = new JScrollPane(list);
        scroll.setPreferredSize(new Dimension(330, 190));
        return scroll;
    }

    private JPanel side() {
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 5, 2));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Позиция склада"));
        buttonPanel.add(new JLabel("Категория:"));
        buttonPanel.add(new JTextField(10));
        buttonPanel.add(new JLabel("Поставщик:"));
        buttonPanel.add(new JTextField(10));
        buttonPanel.add(new JLabel("Название:"));
        buttonPanel.add(new JTextField(10));
        buttonPanel.add(new JLabel("Цена:"));
        buttonPanel.add(new JTextField(10));

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.add(new JButton("Добавить"));
        box.add(Box.createVerticalStrut(6));
        box.add(new JButton("Изменить"));
        box.add(Box.createVerticalStrut(6));
        box.add(new JButton("Удалить"));

        JPanel unitePanel = new JPanel(new BorderLayout(10, 10));
        unitePanel.add(buttonPanel, BorderLayout.NORTH);
        unitePanel.add(box, BorderLayout.CENTER);
        return unitePanel;
    }

    private JLabel status() {
        return new JLabel("Готово. Позиций: " + lst.length);
    }

    public static void printTree(Component c, int depth) {
        if (c == null) return;
        String indent = "  ".repeat(depth);
        String className = c.getClass().getSimpleName();
        if (c instanceof JPanel panel) {
            String layoutName = (panel.getLayout() != null) ? panel.getLayout().getClass().getSimpleName() : "null";
            System.out.println(indent + className + " [" + layoutName + "]");
            for (Component child : panel.getComponents()) {
                printTree(child, depth + 1);
            }
        } else if (c instanceof JScrollPane scrollPane) {
            System.out.println(indent + className);
            if (scrollPane.getViewport() != null && scrollPane.getViewport().getView() != null) {
                printTree(scrollPane.getViewport().getView(), depth + 1);
            }
        } else {
            System.out.println(indent + className);
        }
    }
}
