func search(nums []int, target int) int {
	left, right := 0, len(nums) -1 

	for left <= right {
		mid := left + (right - left) / 2

		if nums[mid] == target {
			return mid
		} else if nums[mid] < nums[right] {
			// right side is increasing
			// which side is target on ?
			if target > nums[mid] && target <= nums[right] {
				// move right
				left = mid + 1
			} else {
				right = mid - 1
			}
		} else {
			// right is decreasing
			if target < nums[mid] && target >= nums[left] {
				right = mid - 1 
			} else {
				left = mid + 1
			}
		}
	}

	return -1
}
