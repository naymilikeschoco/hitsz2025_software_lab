package edu.hitsz.strategy;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.bullet.BaseBullet;

import java.util.List;

public class ShootNull implements ShootStrategy{
    @Override
    public List<BaseBullet> shoot(AbstractAircraft aircraft){return null;}
}
