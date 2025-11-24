package Question4;

public class Author {
    //variable
    private String name;
    private String email;
    private String gender;

    //constructor
    public Author(String name, String email,String gender)
    {
        this.name=name;
        this.email=email;
        this.gender=gender;
    }

    @Override
    public String toString() {
        return (" Author["+
                " name:"+name+
                " email:"+email+
                " gender:"+gender+"]");
    }
}