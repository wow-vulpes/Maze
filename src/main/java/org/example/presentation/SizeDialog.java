package org.example.presentation;

import org.example.domain.MazeConfig;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;

/**
 * Панель диалога для выбора размеров лабиринта.
 */
public class SizeDialog extends JPanel {
    @Serial
    private static final long serialVersionUID = 1L;
    private static final int DEFAULT_SIZE = 10;

    /** ширина лабиринта */
    private final JSpinner widthSpinner;

    /** высота лабиринта */
    private final JSpinner heightSpinner;

    /**
     * Создаёт панель с полями ввода ширины и высоты.
     */
    private SizeDialog() {
        setLayout(new GridLayout(2, 2));

        widthSpinner = new JSpinner(new SpinnerNumberModel(DEFAULT_SIZE, MazeConfig.MIN_SIZE, MazeConfig.MAX_SIZE, 1));
        heightSpinner = new JSpinner(new SpinnerNumberModel(DEFAULT_SIZE, MazeConfig.MIN_SIZE, MazeConfig.MAX_SIZE, 1));

        add(new JLabel("Width:"));
        add(widthSpinner);

        add(new JLabel("Height:"));
        add(heightSpinner);
    }

    /**
     * Показывает диалог выбора размера лабиринта.
     *
     * @return Dimension(width, height) или null, если отмена
     */
    protected static Dimension showSizeDialog() {
        SizeDialog panel = new SizeDialog();

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Choose maze size",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        return new Dimension(
                (int) panel.widthSpinner.getValue(),
                (int) panel.heightSpinner.getValue()
        );
    }
}