package edu.hitsz.dao;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class RankingDaoImpl implements DAO{

    private List<Ranking> rankingList;
    private static final String FILE_NAME = "rankings.dat";

    public RankingDaoImpl() {
        rankingList = new ArrayList<>();
        loadRankingsFromFile();

    }

    @Override
    public void addRanking(String playerName, int score) {
        Ranking newRanking = new Ranking(playerName, score);
        rankingList.add(newRanking);
        sortAndRank();
        saveRankingsToFile();
    }

    // 删除指定位置的记录
    @Override
    public void deleteRanking(int index) {
        if (index >= 0 && index < rankingList.size()) {
            rankingList.remove(index);
            sortAndRank(); // 重新排序和排名
            saveRankingsToFile(); // 保存到文件
        }
    }

    // 排序并设置排名
    private void sortAndRank() {
        // 按分数降序排序
        Collections.sort(rankingList);

        // 设置排名
        for (int i = 0; i < rankingList.size(); i++) {
            rankingList.get(i).setRank(i + 1);
        }
    }

    // 获取所有记录
    @Override
    public List<Ranking> getAll() {
        return this.rankingList;
    }


    // 保存到文件
    private void saveRankingsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Ranking ranking : rankingList) {
                writer.println(ranking.toString());
            }
        } catch (IOException e) {
            System.err.println("保存排行榜失败: " + e.getMessage());
        }
    }

    private void loadRankingsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                // 跳过空行
                if (line.isEmpty()) {
                    continue;
                }

                // 解析表格格式：| 排名 | 姓名 | 分数 | 时间 |
                Ranking ranking = parseTableFormat(line);
                if (ranking != null) {
                    rankingList.add(ranking);
//                    System.out.println("成功加载: " + ranking.getPlayerName() + " - " + ranking.getScore() + "分");
                } else {
                    System.err.println("解析失败: " + line);
                }
            }
            sortAndRank(); // 加载后重新排序和排名

        } catch (FileNotFoundException e) {
            System.err.println("加载排行榜失败: " + e.getMessage());
        }
    }

    // 专门解析表格格式的方法
    private Ranking parseTableFormat(String line) {
        try {
            // 按 | 分割
            String[] parts = line.split("\\|");

            // 清理每个部分，移除空格和空字符串
            List<String> cleanParts = new ArrayList<>();
            for (String part : parts) {
                String cleaned = part.trim();
                if (!cleaned.isEmpty()) {
                    cleanParts.add(cleaned);
                }
            }

            // 表格格式应该是: [排名, 姓名, 分数, 时间]
            if (cleanParts.size() >= 4) {
                String name = cleanParts.get(1);
                int score = Integer.parseInt(cleanParts.get(2));
                Date time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(cleanParts.get(3));

                // 创建 Ranking 对象
                return new Ranking(name, score, time);
            } else {
                System.err.println("格式错误，期望至少4部分，实际" + cleanParts.size() + "部分: " + line);
            }
        } catch (Exception e) {
            System.err.println("解析表格格式失败: " + line + ", 错误: " + e.getMessage());
        }
        return null;
    }
}
