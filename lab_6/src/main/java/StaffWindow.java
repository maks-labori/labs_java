
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.DefaultListModel;
import java.awt.*;
public class StaffWindow extends JFrame {
    private final JLabel status_bar = new JLabel("Готово");
    private final Catalog catalog = new Catalog();

    private final DefaultListModel<Good> listModel = new DefaultListModel<>();
    private final JList<Good> goodJList = new JList<>(listModel);
    private final JTextField field_category = new JTextField(10);
    private final JTextField field_supplier = new JTextField(10);
    private final JTextField field_name = new JTextField(10);
    private final JTextField field_price = new JTextField(10);

    private final JButton button_add = new JButton("Добавить");
    private final JButton button_change = new JButton("Изменить");
    private final JButton button_delete = new JButton("Удалить");

    private final JButton button_approve = new JButton("Принять");
    private final JButton button_subtract = new JButton("Списать");
    private final JButton button_reload = new JButton("Обновить");


    private final JLabel label_total = new JLabel("Готово. Позиций: " + catalog.getAll().size());

    public StaffWindow() {
        listModel.addAll(catalog.getAll());
        setTitle("Cклад");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        buildUI();
        pack();
        setLocationRelativeTo(null);
        initListeners();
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
    }

    private JPanel toolbar() {
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolPanel.add(button_approve);
        toolPanel.add(button_subtract);
        toolPanel.add(button_reload);
//        button_approve.setEnabled(false);
//        button_subtract.setEnabled(false);
        status_bar.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        toolPanel.add(status_bar);
        return toolPanel;
    }

    private JScrollPane center() {
        JScrollPane scroll = new JScrollPane(goodJList);
        scroll.setPreferredSize(new Dimension(330, 190));
        return scroll;
    }

    private JPanel side() {
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 5, 2));
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Позиция склада"));
        buttonPanel.add(new JLabel("Категория:"));
        buttonPanel.add(field_category);
        buttonPanel.add(new JLabel("Поставщик:"));
        buttonPanel.add(field_supplier);
        buttonPanel.add(new JLabel("Название:"));
        buttonPanel.add(field_name);
        buttonPanel.add(new JLabel("Цена:"));
        buttonPanel.add(field_price);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.add(button_add);
        box.add(Box.createVerticalStrut(6));
        box.add(button_change);
        box.add(Box.createVerticalStrut(6));
        box.add(button_delete);
//        button_change.setEnabled(false);
//        button_delete.setEnabled(false);
        JPanel unitePanel = new JPanel(new BorderLayout(10, 10));
        unitePanel.add(buttonPanel, BorderLayout.NORTH);
        unitePanel.add(box, BorderLayout.CENTER);
        return unitePanel;
    }
    private void initListeners() {
        goodJList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && goodJList.getSelectedValue() != null) {
                fillForm(goodJList.getSelectedValue());
            }
        });

        button_add.addActionListener(e -> {
            Result res = catalog.addGood(field_category.getText(), field_supplier.getText(), field_name.getText(), field_price.getText());
            applyResult(res);
        });

        button_change.addActionListener(e -> {
            Result res = catalog.changeGood(goodJList.getSelectedIndex(), field_category.getText(), field_supplier.getText(), field_name.getText(), field_price.getText());
            applyResult(res);
        });

        button_delete.addActionListener(e -> {
            Result res = catalog.removeGood(goodJList.getSelectedIndex());
            applyResult(res);
        });

        button_approve.addActionListener(e -> {
            Result res = catalog.setStatusGood(goodJList.getSelectedIndex(), GoodStatus.ISSUED);
            applyResult(res);
        });

        button_subtract.addActionListener(e -> {
            Result res = catalog.setStatusGood(goodJList.getSelectedIndex(), GoodStatus.WRITTEN_OFF);
            applyResult(res);
        });

        button_reload.addActionListener(e -> {
            applyResult(Result.ok("Список обновлён", null));
        });
    }
    private void fillForm(Good g) {
//        setSelectionButtons(true);
        field_category.setText(g.getCategory());
        field_supplier.setText(g.getSupplier());
        field_name.setText(g.getTitle());
        field_price.setText(String.valueOf(g.getPrice()));
    }
    private void applyResult(Result result) {
        status_bar.setText(result.message);
        label_total.setText("Готово. Позиций: " + catalog.getAll().size());
        if (result.success) {
            listModel.clear();
            listModel.addAll(catalog.getAll());
            clearFields();
//            setSelectionButtons(false);
        }
    }

    private void clearFields() {
        field_category.setText("");
        field_supplier.setText("");
        field_name.setText("");
        field_price.setText("");
    }

//    private void setSelectionButtons(boolean enabled) {
//        button_change.setEnabled(enabled);
//        button_delete.setEnabled(enabled);
//        button_approve.setEnabled(enabled);
//        button_subtract.setEnabled(enabled);
//    }
    private JLabel status() {
        return label_total;
    }
}