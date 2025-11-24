package LabTest_251100610012;

public class Casual {
    private String daily_wages;

    public  Casual(String daily_wages){
        this.daily_wages=daily_wages;
    }

    public String getDaily_wages() {
        return daily_wages;
    }

    @Override
    public String toString() {
        return "Casual{" +
                "daily_wages='" + daily_wages + '\'' +
                '}';
    }
}
