package edu.hitsz.aircraft;

import edu.hitsz.application.Main;

import edu.hitsz.strategy.ShootStraight;
import edu.hitsz.tools.Observer;

/**
 * 精英敌机
 * 可射击
 */
public class EliteEnemy extends Enemy implements Observer {

    /**
     * @param locationX 敌机位置x坐标
     * @param locationY 敌机位置y坐标
     * @param speedX 敌机射出的子弹的基准速度
     * @param speedY 敌机射出的子弹的基准速度
     * @param hp    初始生命值
     */
    public EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp,
                30,
                1,
                new ShootStraight());
    }

    @Override
    public void forward() {
        super.forward();
        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
    }

    @Override
    public void update() {
        //炸弹生效，精英敌机坠毁
        vanish();
    }

}
