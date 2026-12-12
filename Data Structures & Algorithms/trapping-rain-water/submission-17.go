func max(a, b int) int {
	if a > b {
		return a
	}

	return b
}

func min(a, b int) int {
	if a > b {
		return b
	}

	return a
}

func trap(height []int) int {
	total := 0

	prefix := make([]int, len(height))
	suffix := make([]int, len(height))

	prefix[0] = height[0]
	suffix[len(height)-1] = height[len(height) - 1]

	for i := 1; i < len(height); i++{
		prefix[i] = max(height[i], prefix[i-1])
	}
	for i := len(height) - 2; i >= 0; i--{
		suffix[i] = max(height[i], suffix[i+1])
	}

	for i := 0; i < len(height); i++ {
		h := min(prefix[i], suffix[i])
		total += max((h - height[i]), 0)
	}

	return total
}
