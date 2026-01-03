package models;


public class Employee extends Person{
    private double salary;
    private String position;

    public Employee(){
        super();
    }
    public Employee(String name, String surname, String position, double salary){
        super(name, surname);
        setPosition(position);
        setSalary(salary);
    }
    public double getSalary(){
        return salary; }
    public void setSalary(double salary){
        this.salary = salary; }
    public String getPosition(){
        return position; }
    public void setPosition(String position){
        this.position = position; }

    @Override
    public double getAmountOfPayment(){
        return getSalary();
    }
    @Override
    public String toString(){
        return getPosition() + ": " + getId() + "." + getName() + " " + getSurname() + " earns " + getAmountOfPayment() + " tenge.";
    }
}