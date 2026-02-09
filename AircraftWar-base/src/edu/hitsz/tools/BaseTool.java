package edu.hitsz.tools;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.basic.AbstractFlyingObject;

public abstract class BaseTool extends AbstractFlyingObject {

    public BaseTool(int locationX, int locationY, int speedX, int speedY){
        super(locationX, locationY, speedX, speedY);
    }

    /**
     * 道具生效的方法
     * @param hero 英雄机对象
     */
    public void applyEffect(HeroAircraft hero){

    };

}
