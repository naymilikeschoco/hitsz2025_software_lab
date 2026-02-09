package edu.hitsz.aircraft;

import edu.hitsz.strategy.ShootStrategy;
import edu.hitsz.toolFactory.*;
import edu.hitsz.tools.BaseTool;

import java.util.Random;

public class Enemy extends AbstractAircraft{
    public Enemy(int locationX, int locationY, int speedX, int speedY, int hp,
                 int power, int direction, ShootStrategy shootStrategy) {
        super(locationX, locationY, speedX, speedY, hp, power, direction, shootStrategy);
    }

    public BaseTool leftTool() {
        if (hp <= 0) {
            vanish();

            Random random = new Random();
            int randomNumber = random.nextInt(100); // 0~99
            int speedy = this.getSpeedY() + 2;
            // 根据随机数决定掉落哪种道具
            if (randomNumber > 70) {
                ToolFactory toolFactory = new CreateBomb();
                return toolFactory.createTool(this.getLocationX(), this.getLocationY(),0, 5);
            } else if (randomNumber > 55) {
                ToolFactory toolFactory = new CreateFirePlus();
                return toolFactory.createTool(this.getLocationX(), this.getLocationY(), 0, 5);
            } else if (randomNumber > 30) {
                ToolFactory toolFactory = new CreateFire();
                return toolFactory.createTool(this.getLocationX(), this.getLocationY(), 0, 5);
            } else {
                ToolFactory toolFactory = new CreateLife();
                return toolFactory.createTool(this.getLocationX(), this.getLocationY(), 0, 5);
            }
        }
        return null; // 不掉落道具或敌机未死亡时返回null
    }

}
