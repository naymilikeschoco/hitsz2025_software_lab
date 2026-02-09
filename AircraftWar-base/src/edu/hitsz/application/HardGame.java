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

public class HardGame extends Game{
    private static final double rate = 1.1;
    private int bossHp = 600;   //初始血量600

    public HardGame() {
        ELITE_ENEMY_PROBABILITY = 45;   //25%精英
        ELITEPLUS_ENEMY_PROBABILITY = 20;   //20%超级精英
        bossGenerationScore = 3000;
        enemyMaxNumber = 7;
        cycleDuration = 500;
        eliteProbabilityIncreaseRate = 1.15;
        elitePlusProbabilityIncreaseRate = 1.15;
//        enemySpeedIncreaseRate = 1.1;
        enemyHpIncreaseRate = 1.15;
    }

    @Override
    public Image selectImage() {
        return ImageManager.BACKGROUND_IMAGE3;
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
        System.out.println("#####难度提升#####");
        System.out.println("精英敌机概率: " + (ELITE_ENEMY_PROBABILITY - ELITEPLUS_ENEMY_PROBABILITY) + "%");
        System.out.println("超级精英概率: " + ELITEPLUS_ENEMY_PROBABILITY + "%");
        System.out.println("敌机生成周期: " + cycleDuration + "ms");
        System.out.println("敌机血量: " + enemyHp);
        System.out.println("超级敌机血量: " + enemyPlusHp);
    }

    @Override
    public void showEndWindow(){
        SwingUtilities.invokeLater(() -> {
            RankTable.showRankingWindow(2);
        });
    }

    @Override
    public void generateBoss(List<AbstractAircraft> enemyAircrafts) {
        MusicManager.playBossMusic();

        // 检查是否已经有BOSS存在
        boolean bossExists = enemyAircrafts.stream()
                .anyMatch(enemy -> enemy instanceof BossEnemy);

        if (!bossExists) {
            calculateHp();
            EnemyFactory enemyFactory = new CreateBoss();
            enemyAircrafts.add(enemyFactory.createEnemy(
                    Main.WINDOW_WIDTH - ImageManager.BOSS_ENEMY_IMAGE.getWidth(),
                    50,
                    1,
                    0,
                    bossHp
            ));
            System.out.println("Boss血量: " + bossHp);
        }
    }

    private void calculateHp() {
        this.bossHp = (int)(this.bossHp * rate);
    }
}