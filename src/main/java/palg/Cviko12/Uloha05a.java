package palg.Cviko12;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class Uloha05a
{
    public static void main(String[] args)
    {
        // Převod z wall-clock času na UTC
        // (v čem je problém?)
        var utcTime1 = LocalDateTime
                .of(2025, 3, 30, 2, 30)
                .atZone(ZoneId.of("Europe/Prague"))
                .toInstant();

        System.out.println(utcTime1);

        // NA DOMA: najít si přepínač kterým se to specifikuje
        var utcTime2 = LocalDateTime
                .of(2025, 10, 26, 2, 30)
                .atZone(ZoneId.of("Europe/Prague"))
                .toInstant();

        System.out.println(utcTime2);
    }


}
