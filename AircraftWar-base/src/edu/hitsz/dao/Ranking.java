package edu.hitsz.dao;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Ranking implements Comparable<Ranking>{
    private int score;
    private String playerName;
    private int rank;
    private Date time;

    public Ranking(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
        this.time = new Date(); // 自动记录当前时间
    }

    public Ranking(String playerName, int score, Date time) {
        this(playerName, score);
        this.time = time;
    }

    public void setRank(int rank){
        this.rank = rank;
    }

    // 重写 toString 方法
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("| %-3d | %-10s | %-6d | %s |",
                rank, playerName, score, sdf.format(time));
    }

    // 实现 Comparable 接口，用于排序（按分数降序）
    @Override
    public int compareTo(Ranking other) {
        return Integer.compare(other.score, this.score); // 降序排列
    }

    public Object getRank() {
        return this.rank;
    }
    public Object getPlayerName() {
        return this.playerName;
    }
    public Object getScore() {
        return this.score;
    }
    public Object getFormattedTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(time);
    }
}
