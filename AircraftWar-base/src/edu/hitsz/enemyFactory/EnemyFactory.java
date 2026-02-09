package edu.hitsz.enemyFactory;

import edu.hitsz.aircraft.Enemy;

public interface EnemyFactory {
    Enemy createEnemy(int locationX, int locationY, int speedX, int speedY, int hp);
}
