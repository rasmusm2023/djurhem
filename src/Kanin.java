public class Kanin extends Djur {
    public Kanin (String namn, double vikt){
        super (namn, vikt);
    }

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
