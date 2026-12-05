 package org.example;

public class Node <T>
{
    Node left;
    Node right;
    T data;

    public Node(T someObject)
    {
        data = someObject;
        left = null;
        right = null;
    }

    public void setLeft(Node n)
    {
        left = n;
    }
    public void setRight(Node n)
    {
        right = n;
    }
    public Node left()
    {
        return left;
    }
    public Node right()
    {
        return right;
    }
    public String toString()
    {
        return data.toString();
    }

}
