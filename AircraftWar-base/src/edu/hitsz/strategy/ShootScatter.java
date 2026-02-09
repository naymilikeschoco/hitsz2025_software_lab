package edu.hitsz.strategy;


import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class ShootScatter implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){
        List<BaseBullet> res = new LinkedList<>();
        int y = aircraft.getLocationY() - 2*aircraft.direction;
        BaseBullet bullet;
        int shootNum = 3;
        for(int i=0; i<shootNum; i++){
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            // 水平位置分散：从中心向两边
            int offsetX = (i*2 + 1 - shootNum) * 10;
            int bulletX = aircraft.getLocationX() + offsetX;

            int bulletSpeedX = i*2 + 1 - shootNum;  // 水平速度分量，形成扇形
            if(aircraft instanceof HeroAircraft){
                bullet = new HeroBullet(bulletX, y, bulletSpeedX,
                        aircraft.getSpeedY() + 5*aircraft.direction, aircraft.power);
            }
            else {
                bullet = new EnemyBullet(bulletX, y, bulletSpeedX,
                        aircraft.getSpeedY() + 5 * aircraft.direction, aircraft.power);
            }
            res.add(bullet);
        }
        return res;
    }
}
