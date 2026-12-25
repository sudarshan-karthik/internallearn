package org.example;

public class employee {
   private  long employ_id;
    private String employ_name = "name";
    private String email;
//default constructor
    public employee(){

    }
    //parameter constructor
    public employee(long employ_id,String employ_name,String email){
    if(email.contains("@")) {
        this.email =email;
    }else {
        this.email ="invalid";
    }
     this.employ_id = employ_id;
     this.employ_name =employ_name;


    }

    public long getEmploy_id() {
        return employ_id;
    }

    public String getEmploy_name() {
        return employ_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void display(){
        System.out.println("Employname:"+employ_name);
        System.out.println("employee id"+employ_id);
        System.out.println("employee email"+email);
    }


}
