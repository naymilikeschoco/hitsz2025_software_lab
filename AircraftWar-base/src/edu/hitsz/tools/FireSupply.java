package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.strategy.ShootScatter;

public class FireSupply extends BaseTool {

    private static final FireManager fireManager = new FireManager(6000);

    public FireSupply(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void applyEffect(HeroAircraft hero) {
//        hero.setStrategy(new ShootScatter());
        fireManager.activate(hero, new ShootScatter());
    }

}
