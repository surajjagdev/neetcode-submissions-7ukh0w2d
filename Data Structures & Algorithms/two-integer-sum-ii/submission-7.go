func twoSum(numbers []int, target int) []int {
	m := make(map[int]int)

	for i, num := range numbers {
		diff := target - num 

		if p, ok := m[diff]; ok {
			return []int{ p + 1, i + 1}
		}

		m[num] = i
	}


	return []int{}
}
