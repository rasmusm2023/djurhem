public class Kanin extends Djur {
    public Kanin (String namn, double vikt){
        // Kallar på och kör superklassens (Djur) konstruktor. Namn och vikt läggs till och räknaren ökar
        super (namn, vikt);
    }

    // Override skriver över superklassens metoder
    @Override
    public String sort(){
        return "kanin";
    }

    @Override
    public String late(){
        return "knorrar";
    }

    @Override
    public String skotselBehov(){
        return "rörelseutrymme";
    }
}
