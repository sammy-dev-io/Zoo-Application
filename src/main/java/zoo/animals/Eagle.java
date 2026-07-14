/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zoo.animals;

/**
 *
 * @author Admin
 */
public class Eagle extends Animal implements Flyable {
    public Eagle(String name, int age){
        super(name, age);
    }
    
    @Override
    public void makeSound(){
        System.out.println(name + "screeches");
    }
    
    @Override
    public void move(){
        System.out.println(name + "flies through the sky");
    }
    
    @Override
    public void fly(){
        System.out.println(name + "is flying");
    }
}
