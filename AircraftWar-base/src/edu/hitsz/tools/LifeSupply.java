package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;

public class LifeSupply extends BaseTool {
    private int power = 200;
    public LifeSupply(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    @Override
    public void applyEffect(HeroAircraft hero) {
        /*
        补血+20
        */
        hero.decreaseHp(-1 * power);
    }
}
