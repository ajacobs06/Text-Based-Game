package textadventure.commands;

import textadventure.gameobjects.*;

/**
 * Represents the quit command, allowing the player to exit the game.
 * 
 * <p>
 * The quit command signals the end of the game session and provides a summary of the player's
 * current status before termination.
 * </p>
 */
public class Quit extends Command {

    public Quit(){
        this.commandType = CommandType.QUIT;
    }

    @Override
    public String execute(GameState gameState){
        gameLoop.endGame();
        return "Game over:\n" + gameState.getPlayer().toString();
    }

}
