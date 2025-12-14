package com.rockthejvm

class Basics extends App{
  // define a value
  private val meaningOfLife: Int = 42 // const int meaningOfLife = 42

  // Most of the time data types are inferred from the value
  val aBoolean = false

  val aString = "I love Scala"
  val aComposedString = "I" + " " + "love Scala"
  val anInterpolatedString = s"The meaning of life is: $meaningOfLife"

  // expressions = structures that can be reduced to a value
  // compared to other programming languages expressions = instructions
  val anExpression = 2 + 3
  // if expressions
  val ifExpression = if (meaningOfLife > 43) 56 else 999

  // code blocks
  val aCodeBlock = {
    // definition
    val aLocalValue = 67

    // returns the last expression
    aLocalValue + 3
  }

  // define a function
  def myfunction(x: Int, y: String): String = y + " " + x


  // recursive functions
  private def factorial(n: Int): Int = {
    if (n <= 1) 1
    else n * factorial(n-1)
  }

  // In Scala loops are highly discouraged
  factorial(5)

  // The unit type == no meaning value == The equivalent of void
  println("I love Scala")

  def myUnitReturningFunctions(): Unit = {
    print("I don't love unit")
  }


  // calculate the second-highest value in a list
  val list = List.range(1, 5) // same as (1 to 4).toList
  private def getSecondHighest(
                        l: List[Int],
                        highest: Int,
                        secondHighest: Int
                      ): Int = l match {

    case Nil =>
      secondHighest

    case head :: tail =>
      if (head > highest)
        getSecondHighest(tail, head, highest)
      else if (head > secondHighest && head < highest)
        getSecondHighest(tail, highest, head)
      else
        getSecondHighest(tail, highest, secondHighest)
  }

  getSecondHighest(list, list.head, Int.MinValue)
}
