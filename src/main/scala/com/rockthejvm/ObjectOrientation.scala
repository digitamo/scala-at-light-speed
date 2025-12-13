package com.rockthejvm

object ObjectOrientation extends App {
  // class and instance
  class Animal {
    def eat() = println("I'm eating")
  }
  val anAnimal = new Animal {
    val age: Int = 0
  }

  // inheritance
  class Dog(val name: String) extends Animal { // constructor definition
  }

  // you need to put a `val` before the constructor argument for it to be considered a class member
  val aDog = new Dog("Lassie")
  println(aDog.name)

  // subtype polymorphism
  val aDeclaredAnimal: Animal = new Dog("Hachi")
  aDeclaredAnimal.eat()   // The most derived method will be called

  // abstract class 
  abstract class WalkingAnimal {
    val hasLegs = true    // by default public, can use private or protected.
    def walk(): Unit
  }

  // "interface" = ultimate abstract type
  trait Carnivore {
    def eat(animal: Animal): Unit
  }

  // Scala has a single class inhertance with multi trait inhertance
  class Crocodile extends Animal with Carnivore {
    override def eat(animal: Animal): Unit = println("I'm eating you, Animal!")
  }

  // Scala is very permissive with mehtod names
  // Operators in Scala are actaully methods!   1 + 2 is actually 1.+(2)

  val aCroc = new Crocodile
  aCroc.eat(aDog)
  aCroc eat aDog // same as aCroc.eat(aDog) with a syntactic sugar called infix notation

  // Anonymous classes
  val dinosaur = new Carnivore { // craetes an anonymous class that extends Carnivore
    override def eat(animal: Animal): Unit = println("I'm eating you, Dinosaur!")
  }
}
