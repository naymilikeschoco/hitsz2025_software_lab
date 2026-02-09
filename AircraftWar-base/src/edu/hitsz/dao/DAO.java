package edu.hitsz.dao;

import java.util.List;

public interface DAO {
    public List<Ranking> getAll();
    public void addRanking(String playerName, int score);
    public void deleteRanking(int index);
}
