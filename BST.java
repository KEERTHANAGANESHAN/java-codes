class node {
    int data;
    node left;
    node right;
    node(int data) {
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
class BST {
    node root;
    void ins(int num) {
       root =insert(root,num);
    }
    node insert(node root,int num){
      if(root == null) {
        root = new node(num);
        return root;
      } else if(root.data<num) {
        root.right=insert(root.right,num);
      } else if(root.data>num) {
        root.left=insert(root.left,num);
      }
    return root;
 }
 void display(node root){
  if(root != null) {
    System.out.print(root.data+" ");
    display(root.left);
    display(root.right);

  }
}
void dis() {
display(root);
}
}

public class Main
{
public static void main(String[] args) {
BST bst=new BST();
bst.ins(30);
bst.ins(10);
bst.ins(80);
bst.ins(70);
bst.ins(60);
bst.ins(20);
bst.dis();

}
}