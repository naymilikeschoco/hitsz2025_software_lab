package edu.hitsz.enemyFactory;

import edu.hitsz.aircraft.Enemy;
import edu.hitsz.aircraft.BossEnemy;

public class CreateBoss implements EnemyFactory{
    @Override
    public Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        return new BossEnemy(locationX, locationY, speedX, hp);
    }
}
