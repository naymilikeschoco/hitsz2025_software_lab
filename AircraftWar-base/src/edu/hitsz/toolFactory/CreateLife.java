package edu.hitsz.toolFactory;

import edu.hitsz.tools.BaseTool;
import edu.hitsz.tools.LifeSupply;

public class CreateLife implements ToolFactory{
    @Override
    public BaseTool createTool(int locationX, int locationY, int speedX, int speedY){
        return new LifeSupply(locationX, locationY, speedX, speedY);
    }
}
