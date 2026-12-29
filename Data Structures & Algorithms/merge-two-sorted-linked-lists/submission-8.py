# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        h = ListNode(-1)
        curr = h
        n1 = list1
        n2 = list2

        while n1 and n2:
            if n1.val <= n2.val:
                nextN1 = n1.next
                n1.next = None
                curr.next = n1
                n1 = nextN1
            else:
                nextN2 = n2.next
                n2.next = None
                curr.next = n2
                n2 = nextN2

            curr = curr.next

        if n1:
            curr.next = n1

        if n2:
            curr.next = n2

        return h.next