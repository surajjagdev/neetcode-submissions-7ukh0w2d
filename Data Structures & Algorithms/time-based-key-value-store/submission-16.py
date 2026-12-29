class TimeMap:

    def __init__(self):
        self.mp = {} # {key: VAL}; VAL = [(timeStamp, val)] 

    def set(self, key: str, value: str, timestamp: int) -> None:
        if self.mp.get(key) is None:
            self.mp[key] = []

        self.mp[key].append((timestamp, value))
        

    def get(self, key: str, timestamp: int) -> str:
        # find the lastest value if not found
        if self.mp.get(key) is None:
            return ""

        low, high = 0, len(self.mp[key]) - 1

        while low <= high:
            mid = low + (high - low) // 2

            if self.mp[key][mid][0] <= timestamp:
                # time was less than or equal to timestamp
                # but is there a more recent time
                low = mid + 1
            else:
                high = mid - 1

        # print(f"low : {low}; high : {high}")
        return self.mp[key][high][1] if high >= 0 else ""
