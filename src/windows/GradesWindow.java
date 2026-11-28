
package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JLabel;

import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyButton;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class GradesWindow extends JFrame {
    public GradesWindow() {
        setTitle("Grades Window");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));

        BaseTheme baseTheme = new BaseTheme();
        getContentPane().setBackground(baseTheme.primaryBase());

        MyPanel panel = new MyPanel(baseTheme, 10, new BorderLayout(0, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(panel);

        String[] columns = { "Subject", "Grade" };

        Object[][] data = {
                { "Math", 85 },
                { "Science", 72 },
                { "History", 64 },
                { "Programming", 95 },
                { "English", 48 }
        };

        MyTable table = new MyTable(columns, data, baseTheme);
        JScrollPane scrollPane = table.inScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        MyPanel bottomPanel = new MyPanel(
                baseTheme, 10, new BorderLayout(0, 5));

        MyPanel formPanel = new MyPanel(
                baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 10, 10));

        MyPanel actionsPanel = new MyPanel(
                baseTheme, 10, new FlowLayout(FlowLayout.CENTER, 10, 10));

        MyTextField subjectField = new MyTextField("Materia", baseTheme);
        subjectField.setColumns(12);

        MyTextField gradeField = new MyTextField("Nota", baseTheme);
        gradeField.setColumns(5);

        MyButton addButton = new MyButton("Agregar", baseTheme, 10);
        MyButton deleteButton = new MyButton("Borrar", baseTheme, 10);
        MyButton averageButton = new MyButton("Promedio", baseTheme, 10);

        JLabel averageLabel = new JLabel("Promedio: --");
        averageLabel.setForeground(baseTheme.textOverColor());
        averageLabel.setFont(baseTheme.font(Font.BOLD, 14));

        formPanel.add(subjectField);
        formPanel.add(gradeField);
        formPanel.add(addButton);

        actionsPanel.add(deleteButton);
        actionsPanel.add(averageButton);
        actionsPanel.add(averageLabel);

        bottomPanel.add(formPanel, BorderLayout.NORTH);
        bottomPanel.add(actionsPanel, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener((event) -> {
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
        });

        deleteButton.addActionListener((event) -> {
            if (!table.removeSelectedRow()) {
                JOptionPane.showMessageDialog(
                        this, "Selecciona una nota para borrar.");
            }
        });

        averageButton.addActionListener((event) -> {
            double average = table.getAverage();

            if (Double.isNaN(average)) {
                averageLabel.setText("Promedio: --");

                JOptionPane.showMessageDialog(
                        this, "No hay notas");
                return;
            }

            averageLabel.setText(
                    String.format("Promedio: %.2f", average));
        });

        setVisible(true);
    }
}
