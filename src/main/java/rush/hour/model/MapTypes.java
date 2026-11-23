package rush.hour.model;

public enum MapTypes {
    EASY(1),
    NORMAL(2),
    HARD(3),
    CHALLENGING(4);

    private final int id;

    MapTypes(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public String getIdString(){
        return String.valueOf(id);
    }
}
