package textadventure;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;

import textadventure.commands.*;
import textadventure.gameobjects.*;
import textadventure.parser.*;
import textadventure.utils.*;

/**
 * Main class for the game application. Handles game setup, input parsing, and game execution.
 * 
 * <p>
 * This class initializes the game state, reads user input, processes commands, and maintains the game loop.
 * </p>
 */
public class Game {
    static Command userCommand;
    static Parser parser = new Parser();

    static GameState gameState = GameStateFileParser.parse("data/game.txt");
    static Scanner input = new Scanner(System.in);
    static Tokeniser tokeniser = new Tokeniser();

    public static void setup() {
    }

    public static void start() {
    }

    public static void turn(Command command){

    }

    public static void main(String[] args){
        System.out.println("Game Start.");

        while(gameLoop.getGameLoop()){
            System.out.println("\nYou are currently in the " + gameState.getMap().getCurrentRoom().getName());
            System.out.println("Please enter a command:");
            String userInput = input.nextLine();
            tokeniser.tokenise(tokeniser.sanitise(userInput));
            try {
                userCommand = parser.parse(tokeniser.getTokens());
                if(userCommand == null) System.out.println("Unknown command. Type help for the list of commands.");
                else System.out.println(userCommand.execute(gameState));
            }
            catch(CommandErrorException e){
                System.out.println(e.getMessage());
            }
            catch(NullPointerException npe){
                System.out.println("You cannot do that here.");
            }
            tokeniser.clearTokens();
        }


    }

}
