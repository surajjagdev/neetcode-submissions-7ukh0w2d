func topKFrequent(nums []int, k int) []int {
	if k < 1 {
		return []int{}
	}
	// we startoff by creating freq map
	frq := make(map[int]int)

	// we create a bucket array the size of length of nums + 1,
	// bc we cannot exceed it, it is an array of arrays
	bucket := make([][]int, len(nums) + 1)

	for _, num := range nums {
		frq[num] += 1
	}

	// go through every num from frequency
	for key, val := range frq {
		if bucket[val] == nil {
			bucket[val] = make([]int, 0)
		}

		bucket[val] = append(bucket[val], key)
	}

	// top k
	res := make([]int, 0)

	for i := len(bucket) - 1; i >= 0; i-- {
		for j := 0; j < len(bucket[i]); j++ {
			res = append(res, bucket[i][j])

			if len(res) == k {
				return res
			}
		}
	}

	return res
}
