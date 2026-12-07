func isValidSudoku(board [][]byte) bool {
	N := len(board)
	rowMap := make([]map[byte]struct{}, N)
	colMap := make([]map[byte]struct{}, N)
	square := make(map[string]map[byte]struct{})

	for i := range N {
		rowMap[i] = make(map[byte]struct{})
		colMap[i] = make(map[byte]struct{})
	}	

	for r := range N {
		for c := range N {
			if board[r][c] == '.' {
				continue
			}

			val := board[r][c]
			sIndex := fmt.Sprintf("%d,%d", r/3, c/3)

			if _, ok := square[sIndex]; !ok {
				square[sIndex] = make(map[byte]struct{})
			}

			if _, ok := rowMap[r][val]; ok {
				return false
			}
			if _, ok := colMap[c][val]; ok {
				return false
			}
			if _, ok := square[sIndex][val]; ok {
				return false
			}

			rowMap[r][val] = struct{}{}
			colMap[c][val] = struct{}{}
			square[sIndex][val] = struct{}{}
		}
	}

	return true
}
