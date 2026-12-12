class Node
{
    int value;
    Node next;
    Node(int value)
    {
        this.value = value;
        this.next = null;


    }
}
class linked_list
{
public static void main(String[] args) {
    
      Node first=new Node(10);
      Node second=new Node(20);

      first.next=second;
      second.next=null;

      Node temp=first;

      while(temp!=null)
      {
        System.out.println(temp.value);;
       temp=temp.next;
       
      }


}
}