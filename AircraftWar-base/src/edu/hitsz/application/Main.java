package edu.hitsz.application;

import edu.hitsz.StartMenu;

import javax.swing.*;
import java.awt.*;

/**
 * 程序入口
 * @author hitsz
 */
public class Main {

    public static final int WINDOW_WIDTH = 512;
    public static final int WINDOW_HEIGHT = 768;

    public static void main(String[] args) {

        System.out.println("Hello Aircraft War");

        // 获得屏幕的分辨率，初始化 Frame
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        JFrame frame = new JFrame("Aircraft War");
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setResizable(false);
        //设置窗口的大小和位置,居中放置
        frame.setBounds(((int) screenSize.getWidth() - WINDOW_WIDTH) / 2, 0,
                WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        StartMenu.showMenuWindow();
        int selectedMode = StartMenu.getSelectedGameMode();
        Game game;
        switch (selectedMode){
            case 1:
                game = new NormGame();
                break;
            case 2:
                game = new HardGame();
                break;
            default:
                game = new EasyGame();
                break;
        }
        frame.add(game);
        frame.setVisible(true);
        game.action();
    }
}
