package palg.Cviko11;

public class CustomHashMapNode
{
    private long key;
    private Person value;
    private CustomHashMapNode leftChild;
    private CustomHashMapNode rightChild;

    public CustomHashMapNode(long key, Person value)
    {
        this.key = key;
        this.value = value;
    }

    public long getKey() {

        return key;
    }

    public void setKey(long key) {
        this.key = key;
    }

    public Person getValue() {
        return value;
    }

    public void setValue(Person value) {
        this.value = value;
    }

    public CustomHashMapNode getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(CustomHashMapNode leftChild) {
        this.leftChild = leftChild;
    }

    public CustomHashMapNode getRightChild() {
        return rightChild;
    }

    public void setRightChild(CustomHashMapNode rightChild) {
        this.rightChild = rightChild;
    }
}
