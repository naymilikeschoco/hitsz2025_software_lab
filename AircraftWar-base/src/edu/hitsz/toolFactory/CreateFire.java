package edu.hitsz.toolFactory;

import edu.hitsz.tools.BaseTool;
import edu.hitsz.tools.FireSupply;

public class CreateFire implements ToolFactory{
    @Override
    public BaseTool createTool(int locationX, int locationY, int speedX, int speedY){
        return new FireSupply(locationX, locationY, speedX, speedY);
    }
}
