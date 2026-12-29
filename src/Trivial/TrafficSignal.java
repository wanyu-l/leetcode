package Trivial;

public class TrafficSignal {

    //    3894. Traffic Signal Color
    //    If timer == 0, the signal is "Green"
    //    If timer == 30, the signal is "Orange"
    //    If 30 < timer <= 90, the signal is "Red"
    // I have no idea what kind of quesiton this is
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }
}
