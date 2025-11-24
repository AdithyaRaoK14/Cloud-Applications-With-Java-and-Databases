package LabTest_251100610012;

public class Officer {
    private String officer;

    public Officer(String officer){
        this.officer=officer;
    }
    public String getOfficer() {
        return officer;
    }

    @Override
    public String toString() {
        return "Officer{" +
                "officer='" + officer + '\'' +
                '}';
    }
}
