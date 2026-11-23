package rush.hour.model;

public enum InGameChoice {
    SAVE_AND_QUIT_GAME(1),
    QUIT_GAME(2);
    private final int choice;

    InGameChoice(int choice){
        this.choice = choice;
    }

    public String getValue(){
        return String.valueOf(choice);
    }
}
