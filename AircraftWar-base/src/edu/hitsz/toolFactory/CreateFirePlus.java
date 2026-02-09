package edu.hitsz.toolFactory;

import edu.hitsz.tools.BaseTool;
import edu.hitsz.tools.FirePlusSupply;
import edu.hitsz.tools.FireSupply;

public class CreateFirePlus implements ToolFactory {
    @Override
    public BaseTool createTool(int locationX, int locationY, int speedX, int speedY){
        return new FirePlusSupply(locationX, locationY, speedX, speedY);
    }
}
