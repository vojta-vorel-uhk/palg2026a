package palg.Cviko10;

import palg.Messages.Message;

import java.util.ArrayList;
import java.util.Arrays;

public class MergeSorter extends palg.Cviko09.Sorter
{
    public void sort(Message[] sequence)
    {
        sortPart(sequence, 0, sequence.length);
    }

    public void sortPart(Message[] sequence,int start, int end){
        if(end - start <= 1)
            return;
        int part2start = (start+end)/2;
        sortPart(sequence, start, part2start);
        sortPart(sequence, part2start, end);
        var copy1 = Arrays.copyOfRange(sequence, start, part2start);
        var copy2 = Arrays.copyOfRange(sequence, part2start, end);
        Utils.merge(copy1,copy2, sequence, start);
    }
}
