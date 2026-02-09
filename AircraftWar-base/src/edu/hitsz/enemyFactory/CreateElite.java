package edu.hitsz.enemyFactory;

import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.Enemy;

public class CreateElite implements EnemyFactory {
    @Override
    public Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        return new EliteEnemy(locationX, locationY, speedX, speedY, hp);
    }
}
