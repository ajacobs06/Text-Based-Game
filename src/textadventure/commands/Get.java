package textadventure.commands;

import textadventure.gameobjects.*;

/**
 * Represents the get command, allowing the player to pick up an item from the current room and add it to their inventory.
 * 
 * <p>
 * This command checks if the specified item is present in the current room. If the item exists and the player
 * does not already have it, the item is added to the player's inventory and removed from the room. Otherwise,
 * an appropriate message is returned.
 * </p>
 */
public class Get extends Command {
    String item;
    String removing;

    public Get(String item){
        this.item = item;
        this.commandType = CommandType.GET;
    }

    @Override
    public String toString(){
        return "You pick up: " + item;
    }

    @Override
    public String execute(GameState gameState){
        Item i = gameState.getMap().getCurrentRoom().getItem(item);
        Equipment e = gameState.getMap().getCurrentRoom().getEquipment(item);
        if(i != null && !i.getHidden()) item = i.getName();
        else if(e != null && !e.getHidden()) item = e.getName();
        else return "No " + item + " to get.";
        if(gameState.getMap().getCurrentRoom().hasItem(item)){
            if(!gameState.getPlayer().hasItem(item)) {
                gameState.getPlayer().addItem(gameState.getMap().getCurrentRoom().getItemByName(item));
                removing = "item";
            }
            else{
                removing = "owned";
            }
        } else if(gameState.getMap().getCurrentRoom().hasEquipment(item)){
            if(!gameState.getPlayer().hasEquipment(item)){
                gameState.getPlayer().addEquipment(gameState.getMap().getCurrentRoom().getEquipmentByName(item));
                removing = "equipment";
            }
            else{
                removing = "owned";
            }
        }
        else{
            removing = "invalid";
        }
        switch(removing){
            case "item":
                Score.addScore(10);
                gameState.getMap().getCurrentRoom().removeItem(item);
                return toString();
            case "equipment":
                Score.addScore(10);
                gameState.getMap().getCurrentRoom().removeEquipment(item);
                return toString();
            case "owned":
                return "You already have " + item;
            case "invalid":
                return "No " + item + " to get.";
            default:
                return "No " + item + " to get.";
        }
    }
   
}
