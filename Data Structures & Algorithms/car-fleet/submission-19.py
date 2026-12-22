class Solution:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        pairs = []

        for pos, sped in zip(position, speed):
            pairs.append([pos, sped])

        pairs.sort(key = lambda x: -x[0])

        stack = []

        def getTime(pos, sped) -> float:
            d = target - pos

            return d/sped

        for i in range(len(pairs)):
            pos, sped = pairs[i][0], pairs[i][1]
            t = getTime(pos, sped)

            if stack and t <= stack[-1]:
                continue
            stack.append(t)

        return len(stack)