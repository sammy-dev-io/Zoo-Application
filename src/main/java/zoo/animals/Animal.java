/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zoo.animals;

/**
 *
 * @author Admin
 */
public abstract class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }
    
    
    public abstract void makeSound();
    
    public abstract void move();
    
    public void sleep(){
        System.out.println(name + "is sleeping");
    }
}
