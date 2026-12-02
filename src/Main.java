public class Main {
    public static void main (String[] args){
    System.out.println("Djurhemmet öppnar");

    Djur ludde = new Hund("Ludde", 4.2);
    Djur misse = new Katt("Misse", 2.4);
    Djur stampe = new Kanin("Stampe", 1.9);

    Djur[] allaDjur = {ludde, misse, stampe};
    for (Djur djur : allaDjur){
        visaDjur(djur);
    }

    ludde.setVikt(0);
    System.out.println("Antal djur på hemmet: "+Djur.getAntalDjur());
    }
public static void visaDjur(Djur djur){
    System.out.println(djur.getNamn()+" ("+djur.sort()+") "+djur.late()+", väger "+djur.getVikt()+" kg och behöver "+djur.skotselBehov());

}
}
