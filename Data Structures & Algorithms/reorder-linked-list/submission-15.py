# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:
        slow, fast = head, head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        # reverse second half
        curr = slow.next
        slow.next = None
        prev = None

        while curr != None:
            next = curr.next
            curr.next = prev
            prev = curr
            curr = next

        # 2 lists -> prev (reversed), head
        p1, p2 = head, prev

        while p2 != None:
            tmp1 = p1.next
            tmp2 = p2.next

            p1.next = p2
            p2.next = tmp1

            p1 = tmp1
            p2 = tmp2

        return None