func min(a, b int) int {
	if a < b {
		return a
	}

	return b
}

func max(a, b int) int {
	if a < b {
		return b
	}

	return a
}

func maxArea(heights []int) int {
	a := 0
	n, m := 0, len(heights) - 1

	for n < m {
		h := min(heights[n], heights[m])
		i := m - n
		a = max(a, h * i)

		if heights[n] < heights[m] {
			n++
		} else {
			m--
		}
	}

	return a
}
