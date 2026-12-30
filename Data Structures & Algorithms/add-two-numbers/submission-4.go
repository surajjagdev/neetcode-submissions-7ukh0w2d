/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */

func addTwoNumbers(l1 *ListNode, l2 *ListNode) *ListNode {
    dummy := &ListNode{
		Val: -1,
		Next: nil,
	}

	curr := dummy
	carry := 0

	for l1 != nil || l2 != nil || carry != 0 {
		v1 := 0
		v2 := 0

		if l1 != nil {
			v1 = l1.Val
		}
		if l2 != nil {
			v2 = l2.Val
		}

		value := v1 + v2 + carry

		val := value % int(10)
		carry = value / int(10)

		fmt.Printf("value is %d, carry is %d", val, carry)

		curr.Next = &ListNode{
			Val: val,
		}

		if l1 != nil {
			l1 = l1.Next
		}
		if l2 != nil {
			l2 = l2.Next
		}
		curr = curr.Next
	}

	return dummy.Next
}
