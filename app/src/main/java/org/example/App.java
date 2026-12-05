package org.example;

public class App {
    public static void main(String[] args)
    {
      Squirrel cheeks = new Squirrel("Cheeks");
      Node nodeOne = new Node(cheeks);

      Squirrel squeaks = new Squirrel("Squeaks");
      Node nodeTwo = new Node(squeaks);

      Squirrel fluffy = new Squirrel("Fluffy");
      Node nodeThree = new Node(fluffy);

      nodeOne.setLeft(nodeTwo);
      nodeOne.setRight(nodeThree);

      Node retrievedLeft = nodeOne.left();
      Node retrievedRight = nodeOne.right();

      System.out.println("Right Child: " + retrievedRight);
      System.out.println("Left Child: " + retrievedLeft);

      Node nodeFour = new Node(new Squirrel("Baby squirrel 1"));
      Node nodeFive = new Node(new Squirrel("Baby squirrel 2"));
      Node nodeSix = new Node(new Squirrel("Baby squirrel 3"));
      Node nodeSeven = new Node(new Squirrel("Baby squirrel 4"));

      nodeTwo.setLeft(nodeFour);
      nodeTwo.setRight(nodeFive);
      nodeThree.setLeft(nodeSix);
      nodeThree.setRight(nodeSeven);

      System.out.println("Root Left Left: " + nodeOne.left().left());
      System.out.println("Root Left Right: " + nodeOne.left().right());
      System.out.println("Root Right Left: " + nodeOne.right().left());
      System.out.println("Root Right Right: " + nodeOne.right().right());


      Node rootInteger = new Node(2);
      Node leftChildInteger = new Node(1);
      Node rightChildInteger = new Node(3);

      rootInteger.setLeft(leftChildInteger);
      rootInteger.setRight(rightChildInteger);
      System.out.println("Integer Tree root: " + rootInteger);
      System.out.println("Integer Tree left Child: " + rootInteger.left());
      System.out.println("Integer Tree right Child: " + rootInteger.right());

      Node rootString = new Node("M");
      Node leftChildString = new Node("E");
      Node rightChildString = new Node("R");

      rootString.setLeft(leftChildString);
      rootString.setRight(rightChildString);
      System.out.println("Integer Tree root: " + rootString);
      System.out.println("Integer Tree left Child: " + rootString.left());
      System.out.println("Integer Tree right Child: " + rootString.right());


    }
}
