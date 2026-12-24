package macrotracker;

public class TdeeResponse {

    private String name;
    private double tdee;

    public TdeeResponse(String name, double tdee) {
        this.name = name;
        this.tdee = tdee;
    }

    public String getName() {
        return this.name;
    }
    public double getTdee() {
        return this.tdee;
    }

}
