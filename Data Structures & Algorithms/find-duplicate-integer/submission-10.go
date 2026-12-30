func abs(num int) int {
	if num < 0 {
		return -1 * num
	}

	return num
}

func findDuplicate(nums []int) int {
    for _, num := range nums {
		idx := abs(num) - 1

		if nums[idx] < 0 {
			return abs(num)
		}

		nums[idx] = -1 * nums[idx]
	}

	return -1
}
