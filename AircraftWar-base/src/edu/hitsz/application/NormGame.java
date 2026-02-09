package edu.hitsz.application;

import edu.hitsz.RankTable;
import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.BossEnemy;
import edu.hitsz.enemyFactory.CreateBoss;
import edu.hitsz.enemyFactory.EnemyFactory;
import edu.hitsz.music.MusicManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class NormGame extends Game{

    public NormGame() {
        ELITE_ENEMY_PROBABILITY = 35;   //15%精英
        ELITEPLUS_ENEMY_PROBABILITY = 20;   //20%超级精英
        bossGenerationScore = 4500;
        enemyMaxNumber = 5;
        cycleDuration = 600;
        eliteProbabilityIncreaseRate = 1.1;
        elitePlusProbabilityIncreaseRate = 1.1;
//        enemySpeedIncreaseRate = 1.05;
        enemyHpIncreaseRate = 1.1;
    }

    @Override
    public Image selectImage() {
        return ImageManager.BACKGROUND_IMAGE2;
    }

    @Override
    protected void increaseDifficulty() {
        difficultyLevel++;

        // 更新游戏参数
        ELITE_ENEMY_PROBABILITY = Math.min(80,
                (int)(ELITE_ENEMY_PROBABILITY * eliteProbabilityIncreaseRate));
        ELITEPLUS_ENEMY_PROBABILITY = Math.min(40,
                (int)(ELITEPLUS_ENEMY_PROBABILITY * elitePlusProbabilityIncreaseRate));
        enemyHp = Math.min(150, (int)(enemyHp * enemyHpIncreaseRate));
        enemyPlusHp = Math.min(210, (int)(enemyPlusHp * enemyHpIncreaseRate));

        // 减少生成周期（增加敌机生成频率）
        cycleDuration = Math.max(200, cycleDuration - cycleDurationDecrease);

        // 打印难度信息到终端
        printDifficultyInfo();
    }

    @Override
    protected void printDifficultyInfo() {
        System.out.println("难度提升:");
        System.out.println("精英敌机概率: " + (ELITE_ENEMY_PROBABILITY - ELITEPLUS_ENEMY_PROBABILITY) + "%");
        System.out.println("超级精英概率: " + ELITEPLUS_ENEMY_PROBABILITY + "%");
        System.out.println("敌机生成周期: " + cycleDuration + "ms");
        System.out.println("最大敌机数量: " + enemyMaxNumber);
        System.out.println("敌机血量: " + enemyHp);
        System.out.println("超级敌机血量: " + enemyPlusHp);
    }

    @Override
    public void generateBoss(List<AbstractAircraft> enemyAircrafts) {
        MusicManager.playBossMusic();

        // 检查是否已经有BOSS存在
        boolean bossExists = enemyAircrafts.stream()
                .anyMatch(enemy -> enemy instanceof BossEnemy);

        if (!bossExists) {
            EnemyFactory enemyFactory = new CreateBoss();
            enemyAircrafts.add(enemyFactory.createEnemy(
                    Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IMAGE.getWidth(),
                    50,
                    1,
                    0,
                    600
            ));
        }
    }

    @Override
    public void showEndWindow(){
        SwingUtilities.invokeLater(() -> {
            RankTable.showRankingWindow(1);
        });
    }

}
