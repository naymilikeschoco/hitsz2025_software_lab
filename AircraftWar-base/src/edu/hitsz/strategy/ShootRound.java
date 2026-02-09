package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class ShootRound implements ShootStrategy{
    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){
        List<BaseBullet> res = new LinkedList<>();
        int baseOffset = 20;
        int y = aircraft.getLocationY() - 2*aircraft.direction;
        int x = aircraft.getLocationX();
        int speedX = aircraft.getSpeedX();
        int speedY = aircraft.getSpeedY();
        int shootNum = 20;
        BaseBullet bullet;
        for(int i = 0; i < shootNum; i++) {
            // 计算每个子弹的角度
            double angle = 2 * Math.PI * i / shootNum;

            int offsetX = (int) (baseOffset * Math.cos(angle));
            int offsetY = (int) (baseOffset * Math.sin(angle));

            int locX = x + offsetX;
            int locY = y + offsetY;
            int SpeedX = speedX + offsetX;
            int SpeedY = speedY + offsetY;
            // 子弹从中心位置发射
            if (aircraft instanceof HeroAircraft){
                bullet = new HeroBullet(locX, locY, SpeedX, SpeedY, aircraft.power);
            }
            else {
                bullet = new EnemyBullet(locX, locY, SpeedX, SpeedY, aircraft.power);
            }
            res.add(bullet);
        }
        return res;
    }
}
