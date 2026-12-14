type KVValue struct {
	value string
	timestamp int
}

type TimeMap struct {
	// we can keep a map of the key value store, but we also need the time 
	// we can store the key in map and value of map is a slice, monotonically increasing 
	kv map[string][]KVValue
}

func Constructor() TimeMap {
	return TimeMap{
		kv: make(map[string][]KVValue),
	}
}

func (this *TimeMap) exists(key string) bool {
	kv := this.kv[key]

	if kv == nil {
		return false
	}

	return true
}

func (this *TimeMap) Set(key string, value string, timestamp int) {
	// check for key existence
	if !this.exists(key) {
		this.kv[key] = make([]KVValue, 0)
	}

	s := KVValue{
		value: value,
		timestamp: timestamp,
	}

	this.kv[key] = append(this.kv[key], s)
}

func (this *TimeMap) Get(key string, timestamp int) string {
	// check for existence first
	if !this.exists(key) {
		return ""
	}

	// do a binary search for the timestamp being the target
	low, high := 0, len(this.kv[key]) - 1
	res := ""

	for low <= high {
		mid := low + (high - low) / 2

		v := this.kv[key][mid]

		if v.timestamp <= timestamp {
			res = v.value
			low = mid + 1
		} else {
			high = mid - 1
		}
	}

	return res
}
