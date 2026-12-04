public class Main {
    public static void main (String[] args){
        System.out.println("Djurhemmet öppnar");

        // Djuren skapas
        Djur ludde = new Hund("Ludde", 4.2);
        Djur misse = new Katt("Misse", 2.4);
        Djur stampe = new Kanin("Stampe", 1.9);

        // Array med alla djur, loopen loopar igenom alla djur i listan och kör visaDjur för varje.
        Djur[] allaDjur = {ludde, misse, stampe};
        for (Djur djur : allaDjur){
            visaDjur(djur);
        }

        // Försöker sätta Luddes vikt till 0. Här testas regeln gällande vikten.
        ludde.setVikt(0);
        System.out.println("Antal djur på hemmet: "+Djur.getAntalDjur());
    }

    // Tar emot vilket djur som helst, kräver ingen if/instanceof pga polymorfism. Java kör rätt sort, läte, skötselBehov beroende på objektet.
    public static void visaDjur(Djur djur){
        System.out.println(djur.getNamn() + " ("+djur.sort() + ") " + djur.late() + ", väger " + djur.getVikt() + " kg och behöver " + djur.skotselBehov());

    }
}
