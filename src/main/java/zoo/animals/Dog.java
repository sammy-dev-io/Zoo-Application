/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zoo.animals;

/**
 *
 * @author Admin
 */
public class Dog extends Animal implements Swimmable{
    public Dog(String name, int age){
        super(name, age);
    }
    
    @Override
    public void makeSound(){
        System.out.println(name + "says: woof!");
    }
    
    @Override
    public void move(){
        System.out.println(name + "runs.");
    }
    
    @Override
    public void swim(){
        System.out.println(name + "is swimming");
    }
    
    public void bark(){
        System.out.println(name + "woof!");
    }
    
    public void bark(int volume){
        System.out.println("woof at volume " + volume);
    }
}
