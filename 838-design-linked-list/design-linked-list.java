class ListNode{
    int val;
    ListNode next;

    ListNode() {}
    ListNode(int val){
        this.val = val;
    }
}

class MyLinkedList {
    ListNode head;
    int size;

    public MyLinkedList() {
        head = new ListNode(0);
        size = 0;
    }

    public int get(int index) {
        if(index < 0 || index >= size) return -1;
        ListNode node = head;

        for (int i = 0; i <= index; i++) {
            node = node.next;
        }
        return node.val;
    }

    public void addAtHead(int val) {
        ListNode newNode = new ListNode(val);

        newNode.next = head.next        ;
        head.next = newNode;  // assign the new head
        size++;

        // addAtIndex(0, val);
    }

    public void addAtTail(int val) {
        ListNode newNode = new ListNode(val);

        ListNode node = head;
        while (node.next != null) {
            node = node.next;
        }

        node.next = newNode;
        size++;

        // addAtIndex(size, val);

    }

    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size) return;

        ListNode node = head;
        ListNode newNode = new ListNode(val);
        for (int i = 0; i < index; i++) {
            node = node.next;
        }

        newNode.next = node.next;
        node.next = newNode;
        size++;
    }

    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size) return;

        ListNode node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }

        node.next = node.next.next;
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