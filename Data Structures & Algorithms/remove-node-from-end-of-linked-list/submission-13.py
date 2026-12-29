# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        # i can set head to sentinel node for easy tracking 
        dummy = ListNode()
        dummy.next = head

        # i can walk to the node to remove
        curr = head

        while curr != None and n > 0:
            curr = curr.next
            n -= 1

        p = dummy

        while curr:
            curr = curr.next
            p = p.next

        # p should be exactly n + 1 elements behind 
        if p:
            p.next = p.next.next

        return dummy.next