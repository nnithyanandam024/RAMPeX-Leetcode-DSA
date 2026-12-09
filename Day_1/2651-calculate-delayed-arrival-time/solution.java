class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        int result = arrivalTime + delayedTime;
        if(result>=24){
            result-=24;
        }
        return result;
    }
}
