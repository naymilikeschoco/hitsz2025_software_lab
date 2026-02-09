package edu.hitsz.enemyFactory;

import edu.hitsz.aircraft.MobEnemy;
import edu.hitsz.aircraft.Enemy;

public class CreateMob implements EnemyFactory {
    @Override
    public Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        return new MobEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
