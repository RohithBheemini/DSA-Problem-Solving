/* Structure of doubly linked list Node
class Node {
  public int data;
  public Node next;
  public Node prev;

  public Node(int x) {
      data = x;
      next = null;
      prev = null;
  }
};*/
class Solution {
    public List<List<Integer>> displayList(Node head) {
        // code here
        Node temp=head;
        ArrayList<Integer> arr=new ArrayList<Integer>();
        while(temp.next!=null){
            arr.add(temp.data);
            temp=temp.next;
        }
        arr.add(temp.data);
        List<List<Integer>> list=new ArrayList<>();
        list.add(arr);
        arr=new ArrayList<>();
        while(temp!=null){
            arr.add(temp.data);
            temp=temp.prev;
        }
        list.add(arr);
        return list;
    }
}