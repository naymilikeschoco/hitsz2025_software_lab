package edu.hitsz.toolFactory;

import edu.hitsz.tools.BaseTool;

public interface ToolFactory {
    BaseTool createTool(int locationX, int locationY, int speedX, int speedY);
}
