package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.strategy.ShootRound;

public class FirePlusSupply extends BaseTool {

    private static final FireManager fireManager = new FireManager(6000);

    public FirePlusSupply(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void applyEffect(HeroAircraft hero) {
//        hero.setStrategy(new ShootRound());
        fireManager.activate(hero, new ShootRound());
    }
}
