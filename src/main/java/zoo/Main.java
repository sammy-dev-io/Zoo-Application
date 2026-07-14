/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package zoo;

import zoo.animals.*;
/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args){
        Dog dog = new Dog("Bingo ", 3);
        Eagle eagle = new Eagle("sharp Eye ", 5);
        Penguin penguin = new Penguin ("Penny ", 2);
        
        System.out.println("===DOG DETAILS===");
        dog.makeSound();
        dog.move();
        dog.swim();
        dog.sleep();
        dog.bark();
        dog.bark(8);
        
        System.out.println("===EAGLE DETAILS===");
        eagle.makeSound();
        eagle.move();
        eagle.fly();
        eagle.sleep();
        
        System.out.println();
        
        System.out.println("===PENGUIN DETAILS");
        penguin.makeSound();
        penguin.move();
        penguin.swim();
        penguin.fly();
        penguin.sleep();
    }
}
