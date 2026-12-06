package rush.hour.gameengine;

public class GameEngine {
    Game game;

    public GameEngine(Game game){
        this.game = game;
        game.init();
    }

    public void run(){


        while (game.getIsRunning()){
            game.processInput();

            game.update();

            game.render();
        }
    }

    public void terminate(){
        game.terminate();
    }
}
