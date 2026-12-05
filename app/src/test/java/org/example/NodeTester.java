package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NodeTester
{
    Node root = new Node(new Squirrel ("Root Squirrel"));
    Node child = new Node(new Squirrel("Child"));
    @Test
    public void testSetLeftAndCallLeft()
    {
       root.setLeft(child);
       assertEquals("Child", root.left().toString());
    }
    @Test
    public void testSetRightAndCallRight()
    {
        root.setRight(child);
        assertEquals("Child", root.right().toString());
    }
}
