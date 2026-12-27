
func getLowest(nums []int) int {
	left, right := 0, len(nums) - 1

	for left < right {
		mid := left + (right - left) / 2

		if nums[mid] < nums[right] {
			right = mid
		} else {
			left = mid + 1
		}
	}

	return right
}

func search(nums []int, target int) int {
	// find lowest element index
	// redo ptrs
	left, right := 0, len(nums) - 1
	lowestIdx := getLowest(nums)

	if target >= nums[lowestIdx] && target <= nums[right] {
		left = lowestIdx
	} else {
		right = lowestIdx - 1
	}

	for left <= right {
		mid := left + (right - left) / 2
		if nums[mid] == target {
			return mid
		} else if nums[mid] < target {
			left = mid + 1
		} else {
			right = mid - 1
		}
	}

	return -1
}
