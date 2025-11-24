package LabTest_251100610012;

public class Teacher {
    private String subject;
    private String publication;

    public Teacher( String subject, String publication){
        this.subject=subject;
        this.publication=publication;
    }
    public String getSubject() {
        return subject;
    }

    public String getPublication() {
        return publication;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "subject='" + subject + '\'' +
                ", publication='" + publication + '\'' +
                '}';
    }

}
