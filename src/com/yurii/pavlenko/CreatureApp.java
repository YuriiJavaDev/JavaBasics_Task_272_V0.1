package com.yurii.pavlenko;

/**
 * Entry point to demonstrate in-place behavior modification.
 */
public class CreatureApp {

    public static void main(String[] args) {
        // Creating an object using an anonymous inner class
        MagicalCreature uniqueCreature = new MagicalCreature() {
            @Override
            public void makeSound() {
                // Unique sound for this specific instance
                System.out.println("Croak-croak!");
            }
        };

        // Trigger the unique sound
        uniqueCreature.makeSound();
    }
}