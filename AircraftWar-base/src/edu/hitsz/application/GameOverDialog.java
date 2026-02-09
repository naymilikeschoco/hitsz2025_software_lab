package edu.hitsz.application;

import javax.swing.*;
import java.awt.*;

public class GameOverDialog {

    public static String showGameOverDialog(int score) {
        // 创建自定义面板
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 创建消息标签（包含模式信息）
        JLabel messageLabel = new JLabel("<html><div style='text-align: center;'>"
                + "<b style='font-size: 14px; color: #FF6B00;'>游戏结束！</b><br>"
                + "你的得分: <b style='color: #2196F3;'>" + score + "</b>"
                + "</div></html>");
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // 创建输入区域
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel inputLabel = new JLabel("请输入你的名字:");
        JTextField nameField = new JTextField(15);

        inputPanel.add(inputLabel);
        inputPanel.add(nameField);

        panel.add(messageLabel, BorderLayout.NORTH);
        panel.add(inputPanel, BorderLayout.CENTER);

        // 显示对话框
        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "游戏结束",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            String playerName = nameField.getText().trim();
            if (playerName.isEmpty()) {
                playerName = "匿名玩家";
            }
            return playerName;
        } else {
            return "匿名玩家";
        }
    }

}
