package org.example.presentation;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;

/**
 * Панель диалога для выбора координат пути (start/end).
 */
public class PathDialog extends JPanel {
    @Serial
    private static final long serialVersionUID = 1L;

    /** поле для выбора стартовой Y координаты */
    private final JSpinner y1Spinner;

    /** поле для выбора стартовой X координаты */
    private final JSpinner x1Spinner;

    /** поле для выбора конечной Y координаты */
    private final JSpinner y2Spinner;

    /** поле для выбора конечной X координаты */
    private final JSpinner x2Spinner;

    /**
     * Создаёт панель с полями ввода координат.
     *
     * @param height высота лабиринта (ограничение Y)
     * @param width ширина лабиринта (ограничение X)
     */
    private PathDialog(int height, int width) {
        setLayout(new GridLayout(4, 2, 5, 5));

        y1Spinner = new JSpinner(new SpinnerNumberModel(0, 0, height - 1, 1));
        x1Spinner = new JSpinner(new SpinnerNumberModel(0, 0, width - 1, 1));
        y2Spinner = new JSpinner(new SpinnerNumberModel(height - 1, 0, height - 1, 1));
        x2Spinner = new JSpinner(new SpinnerNumberModel(width - 1, 0, width - 1, 1));

        add(new JLabel("Start Y:"));
        add(y1Spinner);

        add(new JLabel("Start X:"));
        add(x1Spinner);

        add(new JLabel("End Y:"));
        add(y2Spinner);

        add(new JLabel("End X:"));
        add(x2Spinner);
    }

    /**
     * Показывает диалог выбора координат пути.
     *
     * @param height высота лабиринта
     * @param width ширина лабиринта
     * @return массив {startY, startX, endY, endX} или null, если отмена
     */
    protected static int[] showPathDialog(int height, int width) {
        PathDialog panel = new PathDialog(height, width);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Select path coordinates",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        return new int[]{
                (int) panel.y1Spinner.getValue(),
                (int) panel.x1Spinner.getValue(),
                (int) panel.y2Spinner.getValue(),
                (int) panel.x2Spinner.getValue()
        };
    }
}