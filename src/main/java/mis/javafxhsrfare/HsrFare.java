package mis.javafxhsrfare;

public class HsrFare {

    private String[] stations = {"台北", "台中", "嘉義", "左營"};

    // 票價表：price[起點][終點]
    private int[][] price = {
        {0, 700, 1350, 1490},
        {700, 0, 650, 790},
        {1350, 650, 0, 140},
        {1490, 790, 140, 0}
    };

    private int fromIndex = 0;
    private int toIndex = 1;

    public String[] getStations() {
        return stations;
    }

    public void setTrip(int from, int to) {
        this.fromIndex = from;
        this.toIndex = to;
    }

    public int getFare(boolean child) {
        int baseFare = price[fromIndex][toIndex];
        if (child) {
            return baseFare / 2;
        }
        return baseFare;
    }

    public int getTotalFare(boolean child, int count) {
        return getFare(child) * count;
    }
}