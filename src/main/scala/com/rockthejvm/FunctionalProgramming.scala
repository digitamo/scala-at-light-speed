package com.rockthejvm

object FunctionalProgramming extends App {

  // Scala is an OO language
  class Person(name: String) {
    def apply(age: Int): Unit = println(s"I have aged $age years")
  }

  val bob = new Person("Bob")
  bob.apply(43)
  bob(43) // Invoking bob as a function == bob.apply(43)

  /*
  Scala runs on the JVM, which inheritly treats functions as a second-class citizen

  This goes against the functional programming paradigm, where we'd want to:
    - pass functions as parameters
    - return functions
    - compose functions

  Conculsion: FunctionX: Function1, Function2, Function3, ... Function22
  Function22 is the maximum number of parameters a function can have in Scala
   */

  val simpleIncrementer = new Function1[Int, Int] {
    override def apply(arg: Int): Int = arg + 1
  }

  simpleIncrementer(23) // 24
  simpleIncrementer(23) // 24
  // defined a function!

  // ALL Scala functions are instances of FunctionX types.

  // Syntactic sugar

  // arrow syntax
  val doubler: Int => Int = (x: Int) => x * 2
  // equivalent to: val doubler: Int => Int = (x: Int) => x * 2
  // also equivalent to:
  // val doubler: Function1[Int, Int] = new Function1[Int, Int] {
  //   override def apply(x: Int): Int = x * 2
  // }
  doubler(23) // 46

  // higher-order functions: takes functions as parameters or returns functions as results or both.
  // in this example, the map function is a higher-order function
  val aMappedList = List(1, 2, 3).map(x => x + 1) // List(2, 3, 4)
  val aFlapMappedList = List(1, 2, 3).flatMap(x => List(x, x * 2)) // List(1, 2, 2, 4, 3, 6)
  println(aFlapMappedList)

  val aFilteredList = List(1, 2, 3, 4, 5).filter(x => x >= 3) // List(3, 4, 5)
  // same as: val aFilteredList = List(1, 2, 3, 4, 5).filter(_ >= 3)
  val allPair = List(1, 2, 3).flatMap(number => List('a', 'b', 'c').map(letter => s"$number-$letter")) // List(1-a, 1-b, 1-c, 2-a, 2-b, 2-c, 3-a, 3-b, 3-c)
  println(allPair)

  // for comprehensions
  val alternativePairs = for {
    number <- List(1, 2, 3)
    letter <- List('a', 'b', 'c')
  } yield s"$number-$letter"
  // same as: val alternativePairs = List(1, 2, 3).flatMap(number => List('a', 'b', 'c').map(letter => s"$number-$letter"))

  // Collections 
  val aList = List(1, 2, 3, 4, 5)
  val first = aList.heads
  val rest = aList.tail
  val aPrependedList = 0 :: aList // List(0, 1, 2, 3, 4, 5)
  val anExtendedList = 0 +: aList :+ 6 // List(0, 1, 2, 3, 4, 5, 6)
  // +: prepends to the front of the list
  // :+ appends to the end of the list


  // sequences
  // The main charaterstic of a sequence is that you can access an element by its index.
  val aSeq: Seq[Int] = Seq(1, 2, 3, 4, 5)
  val accessedElement = aSeq(2) // 3 same as aSeq.apply(2)

  // vectors
  // vectors are optimized for fast access to elements by index.
  val aVector: Vector[Int] = Vector(1, 2, 3, 4, 5)

  // sets 
  // sets are unordered collections of unique elements.
  val aSet: Set[Int] = Set(1, 2, 3, 4, 5)
  aSet.contains(3) // true
  aSet.contains(6) // false
  val addedSet = aSet + 6   // Set(1, 2, 3, 4, 5, 6)
  val removedSet = aSet - 3   // Set(1, 2, 4, 5)

  // ranges
  val aRange: Range = 1 to 1000
  val byTwo = aRange.map(_ * 2).toList

  // tuples 
  // tuples are fixed-size collections of values of different types.
  val aTuple: (Int, String) = (2, "Hello, Scala")
  // tuples can also be expressed as: val aTuple = 2 -> "Hello, Scala". However, the -> syntax is only available for tuples of 2 elements.

  // maps
  // maps are collections of key-value pairs. the key value pairs are the same as tuples.
  val aMap: Map[String, Int] = Map("Alice" -> 25, "Bob" -> 30)

}