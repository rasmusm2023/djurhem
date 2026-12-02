# Djurhem

## Hur kör man programmet?
Öppna `Main.java` i IntelliJ och klicka på den gröna pilen bredvid `main`. Utskriften visas i Run-fönstret längst ner.

Text som visas i Run-fönstret:

```
Djurhemmet öppnar
Ludde (hund) skäller, väger 4.2 kg och behöver promenader
Misse (katt) mjauar, väger 2.4 kg och behöver klappas
Stampe (kanin) knorrar, väger 1.9 kg och behöver rörelseutrymme
Kan inte sätta vikten till 0.0 kg. Vikten är fortfarande 4.2 kg.
Antal djur på hemmet: 3
```

## Felsökning
Jag råkade skriva kommatecken i stället för plustecken i `println`-raderna i metoden `setVikt` i klassen `Djur`, när jag ville sätta ihop text och variabler i utskriften. Det gav röda felmarkeringar i IntelliJ, så programmet gick inte att köra. Jag skickade min kod till AI, som hjälpte mig se att felet bara var fel tecken. Jag hade tänkt som i JavaScript, där man kan skicka flera värden med kommatecken. I Java sätter man ihop text och variabler med `+`.

## Hjälpmedel
Som hjälpmedel använde jag mitt förra projekt i IntelliJ, som hjälpte mig lite att komma igång med syntaxen för delar av koden. Sedan använde jag AI, som ledde och guidade mig genom uppgiften och hjälpte mig felsöka när programmet visade fel som jag inte själv förstod. AI gav mig ingen färdig kod. Jag bad den inte göra uppgiften åt mig, utan att hjälpa mig lära mig genom uppgiften. I stället gav den exempelkod med ett annat tema (böcker), så att jag själv fick översätta den till mitt program. Den påpekade också fel i min kod, som jag sedan rättade själv.

## Ny sort
För att lägga till kaninen behövde jag bara skriva en ny klass, `Kanin`, och lägga till två saker i `Main`:

1. Raden som skapar kaninen: `Djur stampe = new Kanin("Stampe", 1.9);`
2. Kaninen i arrayen: `Djur[] allaDjur = {ludde, misse, stampe};`

Jag behövde inte ändra `visaDjur`, eftersom `visaDjur` tar emot ett `Djur` och Kanin är ett `Djur`. Med hjälp av polymorfism så kör Java kaninens egna `late()` och `sort()`, därför krävs inga `if` i `visaDjur`.

Räknaren ökade automatiskt till 3, eftersom när en kanin lades till så körs Kanins konstruktor och den anropar i sin tur Djurs konstruktor via super, där körs då `antalDjur++` och räknaren går från 2 till 3.