public class Katt extends Djur {
    public Katt(String namn, double vikt){
        // Kallar på och kör superklassens (Djur) konstruktor. Namn och vikt läggs till och räknaren ökar
        super(namn, vikt);
    }

    // Override skriver över superklassens metoder
    @Override
    public String sort(){
        return "katt";
    }

    @Override
    public String late(){
        return "mjauar";
    }

    @Override
    public String skotselBehov(){
        return "klappas";
    }
}
