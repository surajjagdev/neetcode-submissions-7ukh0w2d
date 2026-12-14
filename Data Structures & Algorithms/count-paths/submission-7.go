func uniquePaths(m int, n int) int {
    cache := make([][]int, m)
	
	for i := 0; i < m; i++ {
		cache[i] = make([]int, n)

		for j := 0; j < n; j++ {
			cache[i][j] = -1
		}
	}

	var dfs func(row, col int) int

	directions := [][]int {
		{1, 0}, 
		{0, 1},
	}

	dfs = func(row, col int) int {
		// if out of bounds return 
		if row < 0 || row >= m || col < 0 || col >= n {
			return 0
		}

		if row == m - 1 && col == n - 1 {
			return 1
		}

		// if in cache return
		if cache[row][col] != -1 {
			return cache[row][col]
		}

		paths := 0

		for _, dir := range directions {
			nr, nc := dir[0] + row, dir[1] + col
			paths += dfs(nr, nc)
		}

		cache[row][col] = paths

		return cache[row][col]
	}

	return dfs(0, 0)
}
