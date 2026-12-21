class Solution {
    double getTime(int target, int position, int speed) {
        if(speed == 0) {
            return Double.MAX_VALUE;
        }

        double dest = (float) target - position;
        double s = (float) speed;

        return dest / s;
    }

    public int carFleet(int target, int[] position, int[] speed) {
        // keep a stack and return the length of the stack at the end
        // each car is moving has a starting position and speed.
        // can they reach the fleet before it ? target - position / speed.
        // and if this value is less than or equal to car fleet as last 
        // element in the stack then they will merge into one fleet
        // if they cannot reach they themselves become a fleet themselves
        ArrayDeque<Double> dq = new ArrayDeque<>(); 

        // this would only make sense if the cars were already paired up and sorted
        ArrayList<ArrayList<Integer>> pairs = new ArrayList<>();

        for(int i = 0; i < position.length; i++) {
            ArrayList<Integer> v = new ArrayList<>();
            v.add(position[i]);
            v.add(speed[i]);
            pairs.add(v);
        }

        // sort the pairs array list
        // we want cars with greater positions up front
        pairs.sort((a, b) -> Integer.compare(b.get(0), a.get(0)));

        for(int i = 0;  i < pairs.size(); i++) {
            ArrayList<Integer> pair = pairs.get(i);
            double currTime = getTime(target, pair.get(0), pair.get(1));

            if(!dq.isEmpty() && Double.compare(currTime, dq.peekLast()) <= 0) {
                continue;
            }

            dq.offerLast(currTime);
        }

        return dq.size();
    }
}
