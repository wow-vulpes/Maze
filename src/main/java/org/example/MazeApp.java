package org.example;

import org.example.presentation.MainFrame;

import java.awt.*;

/**
 * Точка входа в приложение "Maze".
 */
public class MazeApp {
    private MazeApp() {}

    /**
     * Запуск приложения.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(MazeApp::run);
    }

    /**
     * Инициализация и запуск главного окна приложения.
     */
    private static void run() {
        MainFrame.createAndShow();
    }
}