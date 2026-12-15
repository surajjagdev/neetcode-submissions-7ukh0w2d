// we can use a min heap
type Item struct {
	Row int
	Col int
	Time int
}

type MinHeap struct {
	Values []Item
	Length int
}

func NewMinHeap() *MinHeap {
	var zero Item
	arr := make([]Item, 1)
	arr[0] = zero

	return &MinHeap {
		Values: arr,
		Length: 0,
	}
}

func (h *MinHeap) percolateUp(i int) {
	for i > 1 {
		parent := i / 2
		curr := h.Values[i].Time
		p := h.Values[parent].Time

		if curr < p {
			// swap
			h.Values[i], h.Values[parent] = h.Values[parent], h.Values[i]
			i = parent
		} else {
			break
		}
	}
}

func (h *MinHeap) percolateDown(i int) {
	n := len(h.Values)

	for 2 * i < n {
		left, right := 2 * i, 2 * i + 1
		curr := h.Values[i].Time

		if right < n && h.Values[right].Time < h.Values[left].Time && h.Values[right].Time < curr {
			h.Values[right], h.Values[i] = h.Values[i], h.Values[right]
			i = right
		} else if h.Values[left].Time < curr {
			h.Values[left], h.Values[i] = h.Values[i], h.Values[left]
			i = left
		} else {
			break
		}
	}
}

func (h *MinHeap) Append(row, col, time int) {
	newItem := Item{
		Row: row,
		Col: col,
		Time: time,
	}
	h.Values = append(h.Values, newItem)
	h.Length += 1
	h.percolateUp(h.Len())
}

func (h *MinHeap) Len() int {
	return len(h.Values) - 1
}

func (h *MinHeap) Pop() Item {
	if h.Len() == 0 {
		var zero Item
		return zero
	}

	curr := h.Values[1]
	h.Values[1] = h.Values[h.Len()]
	h.Values = h.Values[:h.Len()]

	h.percolateDown(1)
	h.Length -= 1

	return curr
}

func swimInWater(grid [][]int) int {
	ROWS, COLS := len(grid), len(grid[0])

	if ROWS == 0 || COLS == 0 {
		return 0
	}

    minHeap := NewMinHeap()
	minHeap.Append(0, 0, grid[0][0])

	directions := [][]int {
		{-1,0},
		{1,0},
		{0,-1},
		{0,1},
	}

	// cant be visiting same cell agian
	visited := make([][]bool, ROWS)

	for r := range visited {
		visited[r] = make([]bool, COLS)

		for c := range visited[r] {
			visited[r][c] = false
		}
	}

	for minHeap.Len() != 0 {
		curr := minHeap.Pop() // return row, col, time
		row, col := curr.Row, curr.Col
		time := curr.Time

		// if we already visited, continue
		if visited[row][col] {
			continue
		}

		if row == ROWS - 1 && col == COLS - 1 {
			return time
		}

		// mark as visited
		visited[row][col] = true

		// go through every direction
		for _, dir := range directions {
			nr, nc := row + dir[0], col + dir[1]

			// if out of bounds continue
			if nr < 0 || nr >= ROWS || nc < 0 || nc >= COLS {
				continue
			}
			newTime := time

			// to visit we just have to wait till water rises
			// then time becomes the max of new time
			if grid[nr][nc] > time {
				newTime = grid[nr][nc]
			}

			minHeap.Append(nr, nc, newTime)
		}
	}

	return -1
}
