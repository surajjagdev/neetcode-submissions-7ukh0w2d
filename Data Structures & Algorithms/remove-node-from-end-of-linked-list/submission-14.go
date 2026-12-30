/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */

func removeNthFromEnd(head *ListNode, n int) *ListNode {
    // create a dummy node
	dummy := &ListNode{
		Val: -1,
		Next: head,
	}


	// move ptr till we are n positions
	// ahead
	slow := head

	for slow != nil && n > 0 {
		slow = slow.Next
		n--
	}

	// move a new ptr till slow hits end
	curr := dummy

	for slow != nil {
		slow = slow.Next
		curr = curr.Next
	}

	// curr points behind nth node
	if curr != nil && curr.Next != nil {
		curr.Next = curr.Next.Next
	}


	return dummy.Next
}
