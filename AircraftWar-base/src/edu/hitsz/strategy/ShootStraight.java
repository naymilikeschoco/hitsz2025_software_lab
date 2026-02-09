package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

public class ShootStraight implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft) {
        List<BaseBullet> res = new LinkedList<>();
        int x = aircraft.getLocationX();
        int y = aircraft.getLocationY() - aircraft.direction*2;
        int speedY = aircraft.getSpeedY() + aircraft.direction*5;
        BaseBullet bullet;
        if(aircraft instanceof HeroAircraft){
            bullet = new HeroBullet(x, y, 0, speedY , aircraft.power);
        }
        else {
            bullet = new EnemyBullet(x, y, 0, speedY, aircraft.power);
        }
        res.add(bullet);
        return res;
    }
}
