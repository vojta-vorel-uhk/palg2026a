package palg.Bonusy;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class Uloha01
{
    public static void main(String[] args) throws IOException
    {
        Path path = Paths.get(System.getProperty("user.dir"),"input", "allWords.txt");
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        String[] words = lines.toArray(new String[0]);
        printAnagrams(words);
    }

    // TODO: Doplň metodu, která bude ze vstupu vybírat dvojice slov, které jsou přesmyčkami
    //  (např. reklama <-> karamel)
    public static void printAnagrams(String[] words)
    {
        //System.out.println(words[111893]+" <-> "+words[36006]);
// POMALÉ ŘEŠENÍ
//        for(var w1 :words) {
//            for(var w2 :words) {
//                var hash1 = Utils.sortString(w1);
//                var hash2 = Utils.sortString(w2);
//                if(hash1.equals(hash2)){
//                    System.out.println(w1+" <-> "+w2);
//                }
//            }
//        }
        var hashMap = new HashMap<String, List<String>>();
        for(var w : words){
            var hash = Utils.sortString(w);
            // roztřídit do hash mapy!
        }
    }
}
