package com.rockthejvm

object ObjectOrientation extends App {
  // class and instance
  class Animal {
    val age: Int = 0
    def eat() = println("I'm eating")
  }
  val anAnimal = new Animal {
    override val age: Int = 1
  }

  // inheritance
  class Dog(val name: String) extends Animal { // constructor definition
  }

  // you need to put a `val` before the constructor argument for it to be considered a class member
  val aDog = new Dog("Lassie")
  println(aDog.name)

  // subtype polymorphism
  val aDeclaredAnimal: Animal = new Dog("Hachi")
  aDeclaredAnimal.eat() // The most derived method will be called

  // abstract class
  abstract class WalkingAnimal {
    val hasLegs = true // by default public, can use private or protected.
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
  val dinosaur =
    new Carnivore { // craetes an anonymous class that extends Carnivore
      override def eat(animal: Animal): Unit = println(
        "I'm eating you, Dinosaur!"
      )
    }

  // Singleton object
  object MySingleton {
    val mySpecialValue = 42
    def mySpecialMethod(): Unit = println("I'm special")

    // The presence of an "apply" method in a class allows instances of the class to be called in a special way
    def apply(x: Int): Int = x + 1
  }

  // You can use a singleton object like a static method in Java
  MySingleton.mySpecialMethod()
  MySingleton(2) // same as MySingleton.apply(2)

  object Animal { // "Companion" object has the same name as the class or a trait
    // companions can access each other's private members
    // singleton Animal and instances of Animal are different things
    // most common use case for companions is to define factory methods

    val canLiveIndefinitely = false
  }

  // members of the companion objects can be accessed without the companion object name, just like static methods in Java
  val animalsCanLiveIndefinitely = Animal.canLiveIndefinitely

  /*
  case classes = light weitght data  structures with some boilerplate

  - companion with apply, which allows instantiation of the case class without the new keyword
  - sensible toString, equals, hashCode, and copy methods
  - serializable
  - pattern matching
   */

  case class Person(name: String, age: Int)
  val bob = Person("Bob", 25) // same as Person.apply("Bob", 25)

  // exceptions
  try {
    throw new RuntimeException("I'm a runtime exception")
  } catch {
    case e: RuntimeException => println("I caught a runtime exception")
    case e: Exception        => println("I caught a regular exception")
  } finally {
    println("I'm in the finally block")
  }

  println("I'm not affected by the exception")

  // generics

  abstract class MyList[T] {
    def head: T
    def tail: MyList[T]
  }

  val aList: List[Int] = List(1, 2, 3)     // List.apply(1, 2, 3)
  val first = aList.head  // Int 
  val rest = aList.tail

  // Point #1: In Scala, we operate on immutable data by default
  // Any modification on a object should return ANOTHER object
  /*
    Benefits: 
      1) works miracles in multithreaded/distributed systems
      2) easier to reason about the code
  */ 

  // Point #2: Scala is a true OO ideal
  val reversedList = aList.reverse
}
