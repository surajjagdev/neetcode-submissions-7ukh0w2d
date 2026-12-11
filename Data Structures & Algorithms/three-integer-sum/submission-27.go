func threeSum(nums []int) [][]int {
	//             i, j, k
	// three spots _, _, _. We pick one, but if 
	// we initially sort we can do a 2 ptr search
	// to dedup we can check prev and just skip duplicate i
	// we can also have duplicate j values, so after 2 ptr 
	// search we just do same duplicate search
	sort.Slice(nums, func(a, b int) bool {
		return nums[a] < nums[b]
	})
	N := len(nums)
	res := make([][]int, 0)

	for i := range N {
		// skip all dups of ith index
		if i > 0 && nums[i] == nums[i - 1] {
			continue
		}

		j, k := i + 1, N - 1

		for j < k {
			curr := nums[i] + nums[j] + nums[k]

			if curr == 0 {
				tmp := []int{nums[i], nums[j], nums[k]}
				res = append(res, tmp)

				j++
				k--

				for j < k && nums[j] == nums[j-1] {
					j++
				}
			} else if curr < 0 {
				j++
			} else {
				k--
			}
		}
	}

	return res
}
