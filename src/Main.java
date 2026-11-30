public class Main {
    public static void main (String[] args){
    System.out.println("Djurhemmet öppnar");

    Djur ludde = new Hund("Ludde", 4.2);
    Djur misse = new Katt("Misse", 2.4);

    System.out.println(ludde.getNamn()+" ("+ludde.sort()+") "+ludde.late()+" och väger "+ludde.getVikt()+" kg");
    System.out.println(misse.getNamn()+" ("+misse.sort()+") "+misse.late()+" och väger "+misse.getVikt()+" kg");

    }}
