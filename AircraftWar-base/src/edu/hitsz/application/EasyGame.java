package edu.hitsz.application;

import edu.hitsz.RankTable;
import edu.hitsz.aircraft.AbstractAircraft;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class EasyGame extends Game{
    public EasyGame() {
        // 修改父类的静态变量
        ELITE_ENEMY_PROBABILITY = 20;   //10%精英
        ELITEPLUS_ENEMY_PROBABILITY = 10;   //10%超级精英
        bossGenerationScore = 1500;    //不生成boss
        enemyMaxNumber = 3;
        cycleDuration = 700;
        eliteProbabilityIncreaseRate = 1;
        elitePlusProbabilityIncreaseRate = 1;
        enemyHpIncreaseRate = 1;
    }

    @Override
    protected void increaseDifficulty(){
        //null
    }

    @Override
    protected void printDifficultyInfo(){
        //null
    }

    @Override
    public Image selectImage() {
        return ImageManager.BACKGROUND_IMAGE;
    }

    @Override
    public void generateBoss(List<AbstractAircraft> enemyAircrafts){
        //无Boss
    }

    @Override
    public void showEndWindow(){
        SwingUtilities.invokeLater(() -> {
            RankTable.showRankingWindow(0);
        });
    }
}
