package edu.hitsz.toolFactory;

import edu.hitsz.tools.BaseTool;
import edu.hitsz.tools.BombSupply;

public class CreateBomb implements ToolFactory{
    @Override
    public BaseTool createTool(int locationX, int locationY, int speedX, int speedY){
        return new BombSupply(locationX, locationY, speedX, speedY);
    }
}
