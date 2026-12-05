package org.example;

public class Node
{
    Node left;
    Node right;
    Squirrel data;

    public Node(Squirrel s)
    {
        data = s;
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
