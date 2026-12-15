package src;

public class Person {
    String name;
    String lastName;

    public void status(){
        System.out.println(name + " Majnoon");
    }

    public String fullName(){
        return name + " " + lastName;
    }

    public void playing(String game){
        System.out.println(name + " is playing " + game);
    }

}
