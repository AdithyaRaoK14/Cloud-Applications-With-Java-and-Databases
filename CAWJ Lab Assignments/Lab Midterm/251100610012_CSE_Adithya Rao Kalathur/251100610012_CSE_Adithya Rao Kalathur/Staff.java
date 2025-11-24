package LabTest_251100610012;

public class Staff {
    private String name;
    private String code;
    

    public Staff(String name,String code){
        this.name = name;
        this.code =code;
    }
    public String getName() {
        return name;

}
    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                '}';
    }

    public void display() {
        System.out.printf("Name: %s, Code: %s\n", name, code);
    }
}

