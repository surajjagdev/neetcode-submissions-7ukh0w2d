/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Next *Node
 *     Random *Node
 * }
 */

func copyRandomList(head *Node) *Node {
    // we need to deep copy
	copyMap := make(map[*Node]*Node)

	curr := head

	for curr != nil {
		cp := &Node{Val: curr.Val}
		copyMap[curr] = cp
		curr = curr.Next
	}

	curr = head

	for curr != nil {
		cp := copyMap[curr]
		cp.Next = copyMap[curr.Next]
		cp.Random = copyMap[curr.Random]
		curr = curr.Next
	}

	return copyMap[head]
}
