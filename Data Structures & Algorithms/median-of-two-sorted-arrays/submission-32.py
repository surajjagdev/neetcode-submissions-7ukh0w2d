class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        # to find median, we need half of the total list
        # since each list is sorted we can take a portion of nums1 and portions 
        # of nums2

        # we know how many to take bc of total, and we should always use smaller 
        # array as ref
        n1, n2 = len(nums1), len(nums2)

        if n1 > n2:
            return self.findMedianSortedArrays(nums2, nums1)

        total = n1 + n2 
        half = ((total + 1) // 2)

        # binary search 
        left, right = 0, n1

        while left <= right:
            p = left + (right - left) // 2 # how many elements to take from num1 array 
            j = half - p # how many elements to take from nums2

            l1, l2 = float("-inf"), float("-inf")
            r1, r2 = float("inf"), float("inf")

            if p > 0:
                l1 = nums1[p-1]
            if p < n1:
                r1 = nums1[p]
            if j > 0:
                l2 = nums2[j-1]
            if j < n2:
                r2 = nums2[j]

            if l1 <= r2 and l2 <= r1:
                # we picked a correct partition
                if total % 2 == 0:
                    leftMax = max(l1, l2)
                    rightMin = min(r1, r2)
                    return float((leftMax + rightMin)/2)
                else:
                    return float(max(l1, l2))
            elif l1 > r2:
                # Too many elements 
                right = p - 1
            else:
                left = p + 1


