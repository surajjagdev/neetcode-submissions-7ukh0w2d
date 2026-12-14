// Store the frequency of elements
type MaxHeap struct {
	Values []int
	Length int
}

func NewMaxHeap(arr []int) *MaxHeap {
	vals := make([]int, 0)
	vals = append(vals, 0)

	m := MaxHeap{
		Values: vals,
		Length: 0,
	}

	m.Heapify(arr)

	return &m
}

// Append
func (m *MaxHeap) Append(freq int) {
	m.Values = append(m.Values, freq)
	m.Length += 1
	m.percolateUp(len(m.Values) - 1)
}


// Length
func (m *MaxHeap) Len() int {
	return m.Length
}


// IsEmpty
func (m *MaxHeap) IsEmpty() bool {
	return m.Len() == 0
}


// percolate up
func (h *MaxHeap) percolateUp(i int) {
	// starting from i, find its parent
	// so long as i is bigger than 1
	for i > 1 {
		parent := i / 2

		if h.Values[i] < h.Values[parent] {
			break
		}

		h.Values[i], h.Values[parent] = h.Values[parent], h.Values[i]
		i = parent
	}
}

func (m *MaxHeap) Heapify(vals []int) {
	// create new array
	m.Values = append([]int{0}, vals...)
	m.Length = len(vals)

	curr := len(m.Values) / 2

	for curr > 0 {
		i := curr
		m.percolateDown(i)
		curr--
	}
}

func (m *MaxHeap) Pop() int {
	if m.Len() == 0 {
		return math.MinInt
	}

	val := m.Values[1]
	// swap last and first element
	m.Values[1] = m.Values[len(m.Values) - 1]
	m.Values = m.Values[:len(m.Values)-1]
	m.Length--
	m.percolateDown(1)

	return val
}


// percolate down
func (h *MaxHeap) percolateDown(i int) {
	n := len(h.Values)

	for 2 * i < n {
		leftChild := 2 * i
		rightChild := 2 * i + 1
		curr := i

		if rightChild < n && h.Values[rightChild] > h.Values[curr] && h.Values[rightChild] > h.Values[leftChild] {
			// swap the right and current
			h.Values[rightChild], h.Values[curr] = h.Values[curr], h.Values[rightChild]
			i = rightChild
		} else if h.Values[leftChild] > h.Values[curr] {
			h.Values[leftChild], h.Values[curr] = h.Values[curr], h.Values[leftChild]
			i = leftChild
		} else {
			break
		}
	}
}

type Node struct {
    // count, time
    count int
    time int
    next *Node
    prev *Node
}

func NewNode(count, time int) *Node {
    return &Node{
        count: count,
        time: time,
    }
}

type LinkedList struct {
    head *Node
    tail *Node
    length int
}

func NewLinkedList () *LinkedList {
    head := NewNode(0, 0)
    tail := NewNode(0, 0)
    head.next = tail
    tail.prev = head

    return &LinkedList {
        head: head,
        tail: tail,
        length: 0,
    }
}

func (ll *LinkedList) Length() int {
    return ll.length
}

func (ll *LinkedList) Append(n *Node) {
    lastNode := ll.tail.prev

    lastNode.next = n
    n.prev = lastNode
    n.next = ll.tail
    ll.tail.prev = n
    ll.length += 1
}

func (ll *LinkedList) Peek() Node {
    return *ll.head.next
}

func (ll *LinkedList) PopLeft() *Node {
    if ll.head.next != ll.tail {
        node := ll.head.next
        node.next.prev = ll.head
        ll.head.next = node.next
        ll.length -= 1

        return node
    }

    return nil
}


func leastInterval(tasks []byte, n int) int {
	mp := make(map[byte]int)

	for _, task := range tasks {
		if _, ok := mp[task]; !ok {
			mp[task] = 0
		}

		mp[task]++
	}
	heap := make([]int, 0)
	
	for _, val := range mp {
		heap = append(heap, val)
	}

	maxHeap := NewMaxHeap(heap)
	q := NewLinkedList()
	time := 0

	for !maxHeap.IsEmpty() || q.Length() != 0 {
		time++

		// if max heap
		if !maxHeap.IsEmpty() {
			v := maxHeap.Pop()

			if v - 1 > 0 {
				node := NewNode(v-1, time+n)
				q.Append(node)
			}
		} else {
			// q is not empty
			node := q.Peek()
			time = node.time
		}

		for q.Length() != 0 && q.Peek().time <= time {
			node := q.PopLeft()
			maxHeap.Append(node.count)
		}
	}

	return time
}
