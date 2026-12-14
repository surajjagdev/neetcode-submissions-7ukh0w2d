func isPalindrome(s string, l, r int) bool {
	for l < r {
		if s[l] != s[r] {
			return false
		}
		l++
		r--
	}

	return true
}

func validPalindrome(s string) bool {
	left, right := 0, len(s) - 1

	for left < right {
		c1 := s[left]
		c2 := s[right]

		if c1 != c2 {
			return isPalindrome(s, left+1, right) || isPalindrome(s, left, right-1)
		}

		left++
		right--
	}

	return true
}
