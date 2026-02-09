package edu.hitsz;

import edu.hitsz.dao.Ranking;
import edu.hitsz.dao.RankingDaoImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class RankTable {
    private JPanel MainPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JScrollPane tableScrollPanel;
    private JTable scoreTable;
    private JButton deleteButton;
    private JLabel DifficultyLabel;
    private JLabel ScoreLabel;

    private int gameMode;
    private static final int EASY = 0;
    private static final int NORM = 1;
    private static final int HARD = 2;

    // 带游戏模式的构造函数
    public RankTable(int gameMode) {
        this.gameMode = gameMode;
        initializeUI();
        updateUIText(); // 根据模式更新界面文本
    }

    public RankTable() {
        this(EASY);
    }

    private void initializeUI() {
        // 你现有的初始化代码
        String[] columnName = {"排名", "玩家姓名", "得分", "记录时间"};
        RankingDaoImpl rankingDao = new RankingDaoImpl();
        List<Ranking> rankingList = rankingDao.getAll();

        Object[][] tableData = new Object[rankingList.size()][4];
        for (int i = 0; i < rankingList.size(); i++) {
            Ranking ranking = rankingList.get(i);
            tableData[i][0] = ranking.getRank();
            tableData[i][1] = ranking.getPlayerName();
            tableData[i][2] = ranking.getScore();
            tableData[i][3] = ranking.getFormattedTime();
        }

        DefaultTableModel model = new DefaultTableModel(tableData, columnName) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        scoreTable.setModel(model);
        tableScrollPanel.setViewportView(scoreTable);

        // 删除按钮事件监听器
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 删除逻辑，使用动态文本
                handleDeleteAction();
            }
        });
    }

    /**
     * 根据游戏模式更新界面文本
     */
    private void updateUIText() {
        String modeName = getModeDisplayName();

        // 更新难度标签
        DifficultyLabel.setText("<html><b>当前难度: " + modeName + "</font></b></html>");

        // 更新窗口标题
        if (MainPanel.getTopLevelAncestor() instanceof JFrame) {
            JFrame frame = (JFrame) MainPanel.getTopLevelAncestor();
            frame.setTitle("排行榜 - " + modeName);
        }

        // 更新按钮文本（如果需要）
        deleteButton.setText("删除选中记录");
    }

    /**
     * 处理删除操作（使用动态文本）
     */
    private void handleDeleteAction() {
        int selectedRow = scoreTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(MainPanel,
                    "请先选择要删除的记录！",
                    "提示 - " + getModeDisplayName(),
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String playerName = (String) scoreTable.getValueAt(selectedRow, 1);
        int score = (Integer) scoreTable.getValueAt(selectedRow, 2);
        String time = (String) scoreTable.getValueAt(selectedRow, 3);

        int result = JOptionPane.showConfirmDialog(
                MainPanel,
                "确定要删除这条记录吗？\n" +
                        "玩家: " + playerName + "\n" +
                        "得分: " + score + "\n" +
                        "时间: " + time,
                "删除",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) scoreTable.getModel();
            model.removeRow(selectedRow);

            RankingDaoImpl rankingDao = new RankingDaoImpl();
            rankingDao.deleteRanking(selectedRow);

            JOptionPane.showMessageDialog(MainPanel,
                    "删除成功！",
                    "删除",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * 获取模式显示名称
     */
    private String getModeDisplayName() {
        switch (gameMode) {
            case EASY: return "简单模式";
            case NORM: return "普通模式";
            case HARD: return "困难模式";
            default: return "未知模式";
        }
    }

    /**
     * 显示窗口（带模式参数）
     */
    public static void showRankingWindow(int gameMode) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame();
            RankTable rankTable = new RankTable(gameMode);
            frame.setContentPane(rankTable.MainPanel);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.pack();
            frame.setSize(500, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("RankTable");
        frame.setContentPane(new RankTable().MainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
