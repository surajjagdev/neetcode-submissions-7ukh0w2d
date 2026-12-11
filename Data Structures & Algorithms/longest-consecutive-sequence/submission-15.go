func max(a, b int) int {
	if a > b {
		return a
	}

	return b
}

func longestConsecutive(nums []int) int {
	// create a map for quick look up
	m := make(map[int]struct{})
	for _, num := range nums {
		m[num] = struct{}{}
	}

	longest := 0

	// go through every number and check if we have a prev element
	// if we dont then locally increment and set max found
	for _, num := range nums {
		// do we have a smaller number, if so, skip
		if _, ok := m[num - 1]; ok {
			continue
		}

		j := 1

		for {
			_, ok := m[num + j]
			
			if !ok {
				break
			}

			j += 1
		}

		longest = max(longest, j)
	}


	return longest
}
