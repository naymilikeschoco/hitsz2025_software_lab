package edu.hitsz.aircraft;

import edu.hitsz.strategy.ShootRound;


public class BossEnemy extends Enemy{
    //(向上发射：-1，向下发射：1)
    /**
     * @param locationX 敌机位置x坐标
     * @param locationY 敌机位置y坐标
     * @param speedX 敌机射出的子弹的基准速度
     * @param hp    初始生命值
     */
    public BossEnemy(int locationX, int locationY, int speedX, int hp) {
        //不向下飞行
        super(locationX, locationY, speedX, 0, hp,
                30,
                1,
                new ShootRound());
    }

}
