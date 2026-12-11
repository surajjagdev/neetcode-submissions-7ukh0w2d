func isValidSudoku(board [][]byte) bool {
	// check if value in single row is unique
	N := len(board)
	rowSet := make([]map[byte]struct{}, N)
	colSet := make([]map[byte]struct{}, N)
	squareSet := make(map[string]map[byte]struct{})

	for i := range N {
		rowSet[i] = make(map[byte]struct{})
		colSet[i] = make(map[byte]struct{})
	}

	for row := range N {
		for col := range N {
			val := board[row][col]

			if val == '.' {
				continue
			}

			squareIndex := fmt.Sprintf("%d,%d", row/3, col/3)

			// init map
			if squareSet[squareIndex] == nil {
				squareSet[squareIndex] = make(map[byte]struct{})
			}

			if _, ok := rowSet[row][val]; ok {
				return false
			}
			if _, ok := colSet[col][val]; ok {
				return false
			}
			if _, ok := squareSet[squareIndex][val]; ok {
				return false
			}

			rowSet[row][val] = struct{}{}
			colSet[col][val] = struct{}{}
			squareSet[squareIndex][val] = struct{}{}
		}
	}

	return true
}
