namespace Common;

public class SimpleStack<E>
{
    class Node{
        internal E element;
        internal Node below;

    }
    private Node top;

    public int Length   {get; private set;}

    public void Push(E item){
        top = new Node{ element = item, below = top};
        Length +=1;
    }

    public E pop(){

        E item = top.element;
        top = top.below;
        Length -=1;
        return item;
    }
}