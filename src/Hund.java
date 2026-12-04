public class Hund extends Djur {
    public Hund(String namn, double vikt){
        // Kallar på och kör superklassens (Djur) konstruktor. Namn och vikt läggs till och räknaren ökar
        super(namn, vikt);
    }

    // Override skriver över superklassens metoder
    @Override
    public String sort(){
        return "hund";
    }

    @Override
    public String late(){
        return "skäller";
    }

    @Override
    public String skotselBehov(){
        return "promenader";
    }
}