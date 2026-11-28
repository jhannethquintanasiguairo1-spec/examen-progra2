
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyButton;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {

    private BaseTheme baseTheme;
    private MyTable table;
    private MyTextField subjectField;
    private MyTextField gradeField;
    private JLabel averageLabel;

    public GradesWindow() {
        setTitle("Gestor de notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));
        setLocationRelativeTo(null);

        baseTheme = new BaseTheme();

        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(panel);

        JLabel titleLabel = new JLabel(
                "Gestor de notas", SwingConstants.CENTER);

        titleLabel.setForeground(baseTheme.textOverColor());
        titleLabel.setFont(baseTheme.font(Font.BOLD, 26));

        panel.add(titleLabel, BorderLayout.NORTH);

        String[] columns = { "Subject", "Grade" };

        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };

        table = new MyTable(columns, data, baseTheme);

        JScrollPane scrollPane = table.inScrollPane();

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(createBottomPanel(), BorderLayout.SOUTH);

        updateAverage();

        setVisible(true);
    }

    private MyPanel createBottomPanel() {

        MyPanel bottomPanel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 12));

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        MyPanel formPanel = new MyPanel(
                baseTheme, 10, new BorderLayout(10, 0));

        formPanel.setBorderColor(null);

        MyPanel fieldsPanel = new MyPanel(
                baseTheme, 10, new GridLayout(1, 2, 15, 0));

        fieldsPanel.setBorderColor(null);

        subjectField = new MyTextField("Ingrese la materia", baseTheme);
        subjectField.setPreferredSize(new Dimension(100, 36));

        gradeField = new MyTextField("0 - 100", baseTheme);
        gradeField.setPreferredSize(new Dimension(80, 36));

        fieldsPanel.add(createFieldPanel("Materia", subjectField));
        fieldsPanel.add(createFieldPanel("Nota", gradeField));

        MyButton addButton = createButton("Agregar");

        MyPanel addPanel = new MyPanel(
                baseTheme, 10, new BorderLayout());

        addPanel.setBorderColor(null);

        addPanel.add(addButton, BorderLayout.SOUTH);

        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(addPanel, BorderLayout.EAST);

        MyPanel actionsPanel = new MyPanel(
                baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 10, 5));

        actionsPanel.setBorderColor(null);

        MyButton deleteButton = createButton("Borrar");
        MyButton averageButton = createButton("Promedio");

        averageLabel = new JLabel("Promedio: --");

        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 16));

        actionsPanel.add(deleteButton);
        actionsPanel.add(averageButton);
        actionsPanel.add(averageLabel);

        bottomPanel.add(formPanel, BorderLayout.NORTH);
        bottomPanel.add(actionsPanel, BorderLayout.SOUTH);

        addButton.addActionListener((event) -> addGrade());
        deleteButton.addActionListener((event) -> deleteGrade());
        averageButton.addActionListener((event) -> showAverage());

        return bottomPanel;
    }

    private MyPanel createFieldPanel(String text, MyTextField field) {

        MyPanel fieldPanel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 5));

        fieldPanel.setBorderColor(null);

        JLabel label = new JLabel(text);

        label.setForeground(baseTheme.textOverColor());
        label.setFont(baseTheme.font(Font.PLAIN, 14));

        fieldPanel.add(label, BorderLayout.NORTH);
        fieldPanel.add(field, BorderLayout.CENTER);

        return fieldPanel;
    }

    private MyButton createButton(String text) {

        MyButton button = new MyButton(text, baseTheme, 10);

        button.setPreferredSize(new Dimension(100, 36));

        return button;
    }

    private void addGrade() {

        String subject = subjectField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (subject.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "La materia no puede estar vacía.");
            return;
        }

        int grade;

        try {
            grade = Integer.parseInt(gradeText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "La nota debe ser un número entero.");
            return;
        }

        if (grade < 0 || grade > 100) {
            JOptionPane.showMessageDialog(
                    this, "La nota debe estar entre 0 y 100.");
            return;
        }

        table.addRow(new Object[] { subject, grade });

        subjectField.setText("");
        gradeField.setText("");

        subjectField.requestFocusInWindow();

        updateAverage();
    }

    private void deleteGrade() {

        if (!table.removeSelectedRow()) {
            JOptionPane.showMessageDialog(
                    this, "Selecciona una nota para borrar.");
            return;
        }

        updateAverage();
    }

    private boolean updateAverage() {

        double average = table.getAverage();

        if (Double.isNaN(average)) {
            averageLabel.setText("Promedio: --");
            return false;
        }

        averageLabel.setText(
                String.format("Promedio: %.2f", average));

        return true;
    }

    private void showAverage() {

        if (!updateAverage()) {
            JOptionPane.showMessageDialog(
                    this, "No hay notas");
        }
    }
}
