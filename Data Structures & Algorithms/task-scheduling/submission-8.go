type Number interface {
    ~int
}

type MaxHeap[T Number] struct {
    data   []T
    length int
}

func NewMaxHeap[T Number] () *MaxHeap[T] {
    h := &MaxHeap[T] {
        data: make([]T, 1),
        length: 0,
    }
    var zero T
    h.data[0] = zero

    return h
}

func (h *MaxHeap[T]) percolateUp(i int) {
    for i > 1 {
        parent := i / 2

        if h.data[i] < h.data[parent] {
            break
        }

        h.data[i], h.data[parent] = h.data[parent], h.data[i]
        i = parent
    }
}

func (h *MaxHeap[T]) Push(val T) {
    h.data = append(h.data, val)
    h.length += 1
    h.percolateUp(len(h.data) - 1)
}

func (h *MaxHeap[T]) percolateDown(i int) {
    n := len(h.data)

    for 2 * i < n {
        leftChild := 2 * i
        rightChild := 2 * i + 1
        curr := i

        if rightChild < n && h.data[rightChild] > h.data[leftChild] && h.data[rightChild] > h.data[curr] {
            h.data[curr], h.data[rightChild] = h.data[rightChild], h.data[curr]
            i = rightChild
        } else if h.data[leftChild] > h.data[curr] {
            h.data[curr], h.data[leftChild] = h.data[leftChild], h.data[curr]
            i = leftChild
        } else {
            break
        }
    }
}

func (h *MaxHeap[T]) Heapify(vals []T) {
    var zero T
    h.data = append([]T{zero}, vals...)
    h.length = len(vals)

    curr := len(h.data)/2

    for curr > 0 {
        i := curr
        h.percolateDown(i)
        curr--
    }
}

func (h *MaxHeap[T]) Length() int {
    return h.length
}

func (h *MaxHeap[T]) Top() T {
    if h.Length() == 0 {
        var zero T
        return zero
    } 

    return h.data[1]
}

func (h *MaxHeap[T]) Pop() T {
    if h.Length() == 0 {
        var zero T
        return zero
    } 

    val := h.data[1]
    h.data[1] = h.data[len(h.data)-1]
    h.data = h.data[:len(h.data)-1]
    h.length -= 1
    h.percolateDown(1)

    return val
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
    // create a frequency map
    freqMp := make(map[byte]int)

    for _, task := range(tasks) {
        if _, ok := freqMp[task]; !ok {
            freqMp[task] = 0
        }

        freqMp[task] += 1
    }

    // create queue, and max heap
    maxHeap := NewMaxHeap[int]()
    q := NewLinkedList()
    time := 0

    vals := make([]int, 0, len(freqMp))

    for _, val := range freqMp {
        vals = append(vals, val)
    }

    maxHeap.Heapify(vals)

    for maxHeap.Length() != 0 || q.Length() != 0 {
        time += 1

        // dequeue from maxHeap if avail
        if maxHeap.Length() != 0 {
            freq := maxHeap.Pop()

            if freq - 1 > 0 {
                node := NewNode(freq-1, time + n)
                q.Append(node)
            }
        } else {
            // update time to be the same as
            // whatever is first element on the q
            node := q.Peek() // count, time

            time = node.time
        }


        for q.Length() != 0 && q.Peek().time <= time {
            node := q.PopLeft()
            maxHeap.Push(node.count)
        }
    }

    return time
}
