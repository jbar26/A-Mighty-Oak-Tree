package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NodeTester
{
    Node root = new Node(new Squirrel ("Root Squirrel"));
    Node child = new Node(new Squirrel("Child"));
    @Test
    public void testSetLeftAndCallLeftSquirrel()
    {
       root.setLeft(child);
       assertEquals("Child", root.left().toString());
    }
    @Test
    public void testSetRightAndCallRightSquirrel()
    {
        root.setRight(child);
        assertEquals("Child", root.right().toString());
    }

    // Add-On:  Integers and Strings
    Node rootInteger = new Node(10);
    Node childInteger = new Node(5);

    @Test
    public void testSetLeftAndCallLeftInteger()
    {
        rootInteger.setLeft(childInteger);
        assertEquals("5", rootInteger.left().toString());
    }
    @Test
    public void testSetRightAndCallRightInteger()
    {
        rootInteger.setRight(childInteger);
        assertEquals("5", rootInteger.right().toString());
    }
    Node rootString = new Node("A");
    Node childString = new Node("B");

    @Test
    public void testSetLeftAndCallLeftString()
    {
        rootString.setLeft(childString);
        assertEquals("B", rootString.left().toString());
    }
    @Test
    public void testSetRightAndCallRightString()
    {
        rootString.setRight(childString);
        assertEquals("B", rootString.right().toString());
    }
}
