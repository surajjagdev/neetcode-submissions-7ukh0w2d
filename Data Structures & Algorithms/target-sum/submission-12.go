func findTargetSumWays(nums []int, target int) int {
    // branch off using dfs
	var dfs func (i, curr int) int

	cache := make(map[string]int)

	makeKey := func(i, t int) string {
		return fmt.Sprintf("%d,%d", i, t)
	}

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

		if v, ok := cache[makeKey(i, curr)]; ok {
			return v
		}

		
		res := 0
		// 2 decisions add current num
		res += dfs(i + 1, curr + nums[i])
		// substract curr num
		res += dfs(i + 1, curr - nums[i])

		cache[makeKey(i, curr)] = res

		return res
	}

	return dfs(0, 0)
}
