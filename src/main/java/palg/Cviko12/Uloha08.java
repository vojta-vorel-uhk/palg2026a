package palg.Cviko12;

import java.nio.charset.StandardCharsets;
import java.text.Normalizer;

public class Uloha08
{
    public static void main(String[] args)
    {
        String a = "práce";
        String b = "práce";

        // TODO: Co se vypíše?
        if(a.equals(b))
            System.out.println("OK");
        else
            System.out.println("NOT OK");
        var n1 = Normalizer.normalize(a,Normalizer.Form.NFC);
        var n2 = Normalizer.normalize(b,Normalizer.Form.NFC);
        if(n1.equals(n2))
            System.out.println("OK");
        else
            System.out.println("NOT OK");
    }
}
