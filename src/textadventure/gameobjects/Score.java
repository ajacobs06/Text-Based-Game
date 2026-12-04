package textadventure.gameobjects;

public class Score {
    static int score = 100;

    public Score(){
        score = 100;
    }

    public static void addScore(int number){
        score += number;
    }

    public static void removeScore(int number){
        score -= number;
    }

    public static int getScore(){
        return score;
    }
}
