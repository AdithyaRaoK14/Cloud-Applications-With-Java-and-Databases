package LabTest_251100610012;

public class Typist {
    private String typist;
    private String speed;
    private String regular;
    private String casual;

    public  Typist(String typist,String speed,String regular, String casual){
        this.typist=typist;
        this.speed=speed;
        this.regular=regular;
        this.casual=casual;
    }


    public String getTypist() {
        return typist;
    }

    public String getSpeed() {
        return speed;
    }

    public String getRegular() {
        return regular;
    }

    public String getCasual() {
        return casual;
    }

    @Override
    public String toString() {
        return "Typist{" +
                "typist='" + typist + '\'' +
                ", speed='" + speed + '\'' +
                ", regular='" + regular + '\'' +
                ", casual='" + casual + '\'' +
                '}';
    }
}
