/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zoo.animals;

/**
 *
 * @author Admin
 */
public class Penguin extends Animal implements Swimmable, Flyable {
    public Penguin(String name, int age){
        super(name, age);
    }
    
    @Override
    public void makeSound(){
        System.out.println(name + "makes a penguin sound.");
    }
    
    @Override
    public void move(){
        System.out.println(name + "waddles.");
    }
    
    @Override
    public void swim(){
        System.out.println(name + "swims very well");
    }
    
    @Override
    public void fly(){
        System.out.println("Penguins can't fly");
    }
}
