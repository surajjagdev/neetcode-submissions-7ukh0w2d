func uniquePathsWithObstacles(obstacleGrid [][]int) int {
	ROWS, COLS := len(obstacleGrid), len(obstacleGrid[0])
	var dfs func(i, j int) int

	cache := make([][]int, ROWS)

	for i := 0; i < ROWS; i++ {
		cache[i] = make([]int, COLS)

		for j := 0; j < COLS; j++ {
			cache[i][j] = -1
		}
	}

	directions := [][]int {
		{1, 0}, // down
		{0, 1}, // right
	}

	dfs = func(i, j int) int {
		if obstacleGrid[i][j] != 0 {
			return 0
		}

		// have i reached end?
		if i == ROWS - 1 && j == COLS - 1 {
			if obstacleGrid[i][j] == 0 {
				return 1
			}

			return 0
		}

		// explore the bottom and right direction
		// see if we have this posiition cached
		if cache[i][j] != -1 {
			return cache[i][j]
		}

		paths := 0

		for _, dir := range directions {
			nr := i + dir[0]
			nc := j + dir[1]

			// are we out of bounds?
			if nr < 0 || nr >= ROWS || nc < 0 || nc >= COLS {
				continue
			}

			// is this an obstacle?
			if obstacleGrid[nr][nc] != 0 {
				continue
			}

			// add to paths
			paths += dfs(nr, nc)
		}

		cache[i][j] = paths

		return cache[i][j]
	}

	return dfs(0, 0)
}
