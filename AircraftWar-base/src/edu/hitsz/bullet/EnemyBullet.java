package edu.hitsz.bullet;

import edu.hitsz.tools.Observer;

public class EnemyBullet extends BaseBullet implements Observer {

    public EnemyBullet(int locationX, int locationY, int speedX, int speedY, int power) {
        super(locationX, locationY, speedX, speedY, power);
    }

    @Override
    public void update() {
        //炸弹生效，清空敌机子弹
        vanish();
    }
}
