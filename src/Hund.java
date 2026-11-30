public class Hund extends Djur {
    public Hund(String namn, double vikt){
        super(namn, vikt);
    }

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