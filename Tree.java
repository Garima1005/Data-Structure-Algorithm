import java.util.Scanner;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val) {
        this.val = val;
        left = right = null;
    }
}

public class Tree {

    public static void main(String[] args){

    Node root =  createNode();
    display(root);

    }

    static Scanner sc = new Scanner(System.in);

    public static Node createNode(){

        System.out.print("Enter the value:");
        int val = sc.nextInt();

        Node newNode = new Node(val);

        System.out.print("Do you want to add in left: ");
        boolean left = sc.nextBoolean();
        if(left){
            newNode.left = createNode();
        }


        System.out.print("Do you want to add in right: ");
        boolean right = sc.nextBoolean();
        if(right){
            newNode.right = createNode();
        }

        return newNode;
        
    }

    public static void display(Node root){

    if(root == null){
        return;
    }

    display(root.left);
    System.out.print(root.val + " ");
    display(root.right);
    }
}
