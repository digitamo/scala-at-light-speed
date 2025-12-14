package com.rockthejvm

object PatternMatching extends App{
  // switch expression
  val anInteger: Int = 55
  val anOrder = anInteger match {
   case 1 => "first"
   case 2 => "second"
   case 3 => "third"
   case _ => anInteger + "th"
  }

  println(anOrder)
  // Pattern matching is also an expression.

  case class Person(name: String, age: Int)
  val bob = Person("Bob", 25)

  val personGreeting = bob match {
    case Person("Bob", a) => s"Hi, my name is: Bob and I am $a years old" // matches the constructor pattern
    case Person(n, a) => s"Hi, my name is not Bob, it's: $n and I am $a years old" // matches the constructor pattern
    case _ => "Something else"
  }
  println(personGreeting)

  // pattern matching is available in case classes. However, it can be used with regular classes with a bit of extra work.

  // using pattern matching for deconstructing tuples
  val aTuple = ("Bon Jovi", "Rock")
  val bandDescription = aTuple match {
  case (band: String, genre: String) => s"$band belongs to the genre $genre" // pattern matching can be used with type annotations
  case _ => "I don't know this structure"
  }

  // deconstructing lists with pattern matching.
  val aList = (1 to 10).toList      // can invoke toList on a range to get a list without having to use "()" 
  val listDescription = aList match {
    case List(_, 2, _) => "a list of 3 elements where the second element is 2"
    case _ :: 2 :: _ :: Nil => "a list of 3 elements where the second element is 2" // this is the same as the previous case, but it is more concise.
    case _ :: 2 :: _ => "a list of any length with 2 at its second position"
    case _ => "unknown list" // the fallback case with "_" is not necessary, but if a match statement does not match anything it will throw a MatchError
  }
  // the :: operator (cons operator) is actually a case class, that's why is can be use in pattern matching.
  // pattern matching will match aginast the cases in sequence.
  println(listDescription)
}
