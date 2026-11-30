public abstract class Djur {
    private final String namn;
    private double vikt;
    private static int antalDjur;

    public Djur(String namn, double vikt){
        this.namn = namn;
        this.vikt = vikt;
        antalDjur++;
    }
    public static int getAntalDjur() {
        return antalDjur;
    }

    public String getNamn() {
        return namn;
    }

    public double getVikt() {
        return vikt;
    }

    public void setVikt (double nyVikt){
        if(nyVikt > 0){
            vikt = nyVikt;
            System.out.println("Vikt är ändrad till: " +vikt);
        } else {
            System.out.println("Kan inte sätta vikten till "+ nyVikt +" kg. Vikten är fortfarande " +vikt +" kg.");
        }
    }

    public abstract String sort();
    public abstract String late();
    public abstract String skotselBehov();


}
