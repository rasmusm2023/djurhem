public class Katt extends Djur {
    public Katt(String namn, double vikt){
        super(namn, vikt);
    }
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
