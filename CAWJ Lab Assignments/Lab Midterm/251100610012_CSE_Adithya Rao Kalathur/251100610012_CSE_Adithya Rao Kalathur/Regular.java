package LabTest_251100610012;

public class Regular {
    private String regular_wages;

    public Regular(String regular_wages){
        this.regular_wages=regular_wages;
    }

    public String getRegular_wages() {
        return regular_wages;
    }

    @Override
    public String toString() {
        return "Regular{" +
                "regular_wages='" + regular_wages + '\'' +
                '}';
    }
}
