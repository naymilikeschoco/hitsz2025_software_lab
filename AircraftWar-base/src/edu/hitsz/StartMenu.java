package edu.hitsz;

import edu.hitsz.music.MusicManager;

import javax.swing.*;
import java.awt.*;

public class StartMenu {
    private JPanel FormMain;
    private JPanel Top;
    private JButton buttonEasy;
    private JButton buttonNorm;
    private JButton buttonHard;
    private JLabel MusicLabel;
    private JComboBox comboBox;

    private static int selectedGameMode;
    private static final int EASY = 0;
    private static final int NORM = 1;
    private static final int HARD = 2;

    private static JDialog menuDialog;

    public StartMenu() {
        // 初始化音效设置，默认开启
        comboBox.setSelectedIndex(0);

        buttonEasy.addActionListener(e -> {
            selectedGameMode = EASY;
            closeAndStartGame();
        });

        buttonNorm.addActionListener(e -> {
            selectedGameMode = NORM;
            closeAndStartGame();
        });

        buttonHard.addActionListener(e -> {
            selectedGameMode = HARD;
            closeAndStartGame();
        });
    }

    private void closeAndStartGame() {
        // 设置音效状态
        int musicEnabled = comboBox.getSelectedIndex();
        MusicManager.setMusicEnabled(musicEnabled);

        if (menuDialog != null) {
            menuDialog.dispose();
        }
    }
    public static int getSelectedGameMode() {
        return selectedGameMode;
    }

    public static void showMenuWindow() {
        menuDialog = new JDialog((Frame) null, "选择游戏模式", true);
        menuDialog.setContentPane(new StartMenu().FormMain);
        menuDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        menuDialog.pack();
        menuDialog.setSize(500, 600);
        menuDialog.setLocationRelativeTo(null);

        // 显示对话框（这会阻塞，直到对话框关闭）
        menuDialog.setVisible(true);

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("StartMenu");
        frame.setContentPane(new StartMenu().FormMain);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}