func alphaNumeric(s byte) bool {
	return (
		(s >= 'a' && s <= 'z') || 
		(s >= 'A' && s <= 'Z') || 
		(s >= '0' && s <= '9'))
}

func toLower(s byte) byte {
	if s >= 'A' && s <= 'Z' {
		return s + ('a' - 'A') 
	}

	return s
}

func isPalindrome(s string) bool {
	// 2 ptrs at beginning and end of the string
	n, m := 0, len(s) - 1

	for n < m {
		// skip all alphanumeric chars
		for n < m && !alphaNumeric(s[n]) {
			n++
		}
		for n < m && !alphaNumeric(s[m]) {
			m--
		}

		if toLower(s[n]) != toLower(s[m]) {
			return false
		}

		n++
		m--
	}

	return true
}
