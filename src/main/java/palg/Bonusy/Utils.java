package palg.Bonusy;

import java.util.Arrays;

public class Utils {
    public static String sortString(String s){
        var pole = s.toCharArray();
        Arrays.sort(pole);
        return new String(pole);
    }
}
