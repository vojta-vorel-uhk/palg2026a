package palg.Cviko11;

import java.util.ArrayList;

public class CustomHashMap
{
    // TODO: Přepracuj tuto třídu, aby navenek fungovala stejně,
    //  ale operace get a put byly výrazně rychlejší

    private ArrayList<CustomHashMapNode> nodes = new ArrayList<>();
    public Person get(long key)
    {
        for(var n:nodes)
        {
            if(n.getKey() == key)
                return n.getValue();
        }
        return null;
    }

    public void put(long key, Person value)
    {
        nodes.add(new CustomHashMapNode(key, value));
    }
}
