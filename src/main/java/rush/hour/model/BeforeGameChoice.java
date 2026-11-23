package rush.hour.model;

public enum BeforeGameChoice {
    PLAY(1),
    LOAD_GAME(2),
    SHOW_LEADERBOARD(3),
    QUIT_PROGRAM(4);


    private final int choice;

    BeforeGameChoice(int choice){
        this.choice = choice;
    }

    public String getValue(){
        return String.valueOf(choice);
    }
}
