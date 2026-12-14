func findTargetSumWays(nums []int, target int) int {
    // branch off using dfs
	var dfs func (i, curr int) int

	cache := make(map[string]int)

	dfs = func(i , curr int) int {
		if i == len(nums) {
			if target == curr {
				return 1
			}

			return 0
		}

		if i > len(nums) {
			return 0
		}

		key := fmt.Sprintf("%d,%d", i, curr)

		if v, ok := cache[key]; ok {
			return v
		}

		
		res := 0
		// 2 decisions add current num
		res += dfs(i + 1, curr + nums[i])
		// substract curr num
		res += dfs(i + 1, curr - nums[i])

		cache[key] = res

		return res
	}

	return dfs(0, 0)
}
