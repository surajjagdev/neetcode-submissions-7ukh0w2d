class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        # we should try to finish tasks with most freq
        freq = Counter(tasks)

        heap = []

        # we should add these values to a max heap, and should 
        # sort by the time, then the count, key
        for key, value in freq.items():
            heap.append(-value)

        heapq.heapify(heap)

        # also keep a queueu for items next to take, but 
        # cannot reappend right now
        q = deque()

        time = 0

        while heap or q:
            # inc time
            time += 1

            # is the heap non-empty
            if heap:
                # pop first item off heap
                node = heapq.heappop(heap)

                # we get a value and freq
                if -node - 1 != 0:
                    q.append((-node - 1, time + n))

            else:
                # heap is empty, set the time to be 
                # forwarded to first item in q. This must be
                # non-empty bc we are in while loop and if heap is
                # empty then q must be non-empty
                time = q[0][1]

            # lets remove all items in queue that can be removed
            while q and q[0][1] <= time:
                node = q.popleft() # (positive freq, time)
                heapq.heappush(heap, -node[0])

        return time
