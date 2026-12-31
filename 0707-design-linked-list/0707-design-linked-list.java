class MyLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    Node head;
    int size;
    public MyLinkedList() {
        head=null;
        size=0;
    }
    
    public int get(int index) {
        Node temp=head;
        if(index<0 || index>=size){
            return -1;
        } else{
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.data;
    }
    }
    
    public void addAtHead(int val) {
        Node nn = new Node(val);
        nn.next=head;
        head=nn;
        size++;
    }
    
    public void addAtTail(int val) {
        Node temp=head;
        if(head==null){
            Node nn = new Node(val);
            head=nn;
            size++;

        } else{
        while(temp.next!=null){
            temp=temp.next;
        }
        Node nn = new Node(val);
        temp.next=nn;
        size++;
    }
    }
    
    public void addAtIndex(int index, int val) {
        if(index<0 || index>size){
            return;
        } else{
        Node nn= new Node(val);
        if(index==0){
            addAtHead(val);
        } 
        else{
        Node prev=null;
        Node curr=head;
        for(int i=0;i<index;i++){
            prev=curr;
            curr=curr.next;
        }
        nn.next=curr;
        prev.next=nn;
        size++;
        }
    }
}
    
    
    public void deleteAtIndex(int index) {
        if(index<0 || index>=size){
            return;
        } else{
        if(index==0){
            head=head.next;
        }
         else{
            Node temp=head;
            Node prev=null;
        for(int i=0;i<index;i++){
            prev=temp;
            temp=temp.next;
        }
        prev.next=temp.next;
        }
    }
    size--;
}
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */