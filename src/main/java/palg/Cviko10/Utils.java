package palg.Cviko10;

public class Utils {

    // Tato metoda slije obě pole,
    // za předpokladu, že
    public static <T extends Comparable<T>> void merge(
            T[] source1,
            T[] source2,
            T[] target,
            int targetStart)
    {
        int nextA = 0;
        int nextB = 0;
        for(int i=0; i<source1.length+source2.length; i++)
        {
            if(nextA >= source1.length){ // V source1 už nic není
                target[i + targetStart] = source2[nextB];
                nextB++;
            }
            else if(nextB >= source2.length){ // V source2 už nic není
                target[i + targetStart] = source1[nextA];
                nextA++;
            }
            else if(source1[nextA].compareTo(source2[nextB]) < 0){
                target[i + targetStart] = source1[nextA];
                nextA++;
            } else {
                target[i + targetStart] = source2[nextB];
                nextB++;
            }
        }
    }
}
