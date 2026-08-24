import java.util.*;

class node {
    int data;   
    node left;
    node   right;
    node (int data){
        this.data=data;
    }

public int inorder_recurrsive(node root){
    if(root==null) return 0;
    inorder_recurrsive(root.left);
    System.out.print(root.data+" ");
    inorder_recurrsive(root.right);
    return 0;
}
public int preorder_recurrsive(node root){
    if(root==null) return 0;
    System.out.print(root.data+" ");
    preorder_recurrsive(root.left);
    preorder_recurrsive(root.right);
    return 0;
}
public int postorder_recurrsive(node root){
    if(root==null) return 0;
    postorder_recurrsive(root.left);
    postorder_recurrsive(root.right);
    System.out.print(root.data+" ");
    return 0;
}
public int inorder_iterative(node root){
    if(root==null) return 0;

    Stack<node> s=new Stack<>();
    node curr=root;

    while(curr!=null || !s.isEmpty()){
        while(curr!=null){
            s.push(curr);
            curr=curr.left;
        }

        curr=s.pop();
        System.out.print(curr.data+" ");
        curr=curr.right;
    }
    return 0;
}
public int preorder_iterative(node root){
    Stack<node> s=new Stack<>();
    s.push(root);
    while(!s.isEmpty()){
        node curr=s.pop();
        System.out.print(curr.data+" ");
        if(curr.right!=null) s.push(curr.right);
        if(curr.left!=null) s.push(curr.left);
    } 
    return 0;
}
public int postorder_iterative(node root){
    Stack<node> s=new Stack<>();
    node lastVisited=null;
    while(!s.isEmpty() || root!=null){
        if(root!=null){
            s.push(root);
            root=root.left;
        }else{
            node peekNode=s.peek();
            if(peekNode.right!=null && lastVisited!=peekNode.right){
                root=peekNode.right;
            }else{
                System.out.print(peekNode.data+" ");
                lastVisited=s.pop();
            }
        }
    }
    return 0;
}
public static void main(String[] args) {
    
    node root=new node(1);
    root.left=new node(2);
    root.right=new node(3);
    root.left.left=new node(4);
    root.left.right=new node(5);
    root.right.left=new node(6);
    root.right.right=new node(7);

    System.out.println("Inorder Traversal:");
    root.inorder_recurrsive(root);
    System.out.println("\nPreorder Traversal:");
    root.preorder_recurrsive(root);
    System.out.println("\nPostorder Traversal:");
    root.postorder_recurrsive(root);
    System.out.println("\nInorder Iterative Traversal:");
    root.inorder_iterative(root);
    System.out.println("\nPreorder Iterative Traversal:");
    root.preorder_iterative(root);
    System.out.println("\nPostorder Iterative Traversal:");
    root.postorder_iterative(root);
}
}