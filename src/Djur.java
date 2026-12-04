public abstract class Djur {
    // Fält, private för att de inte ska kunna ändras direkt av andra klasser.
    // Static för det som ska vara samma för alla djur.
    // Final för det som aldrig ska ändras.
    private final String namn;
    private double vikt;
    private static int antalDjur;

    // Konstruktor
    public Djur(String namn, double vikt){
        this.namn = namn;
        this.vikt = vikt;
        antalDjur++;
    }

    // Getters
    public static int getAntalDjur() {
        return antalDjur;
    }

    public String getNamn() {
        return namn;
    }

    public double getVikt() {
        return vikt;
    }

    // Setter med regel
    public void setVikt (double nyVikt){
        if(nyVikt > 0){
            vikt = nyVikt;
            System.out.println("Vikt är ändrad till: " +vikt);
        } else {
            System.out.println("Kan inte sätta vikten till "+ nyVikt +" kg. Vikten är fortfarande " +vikt +" kg.");
        }
    }

    // Abstrakta metoder
    public abstract String sort();
    public abstract String late();
    public abstract String skotselBehov();


}
