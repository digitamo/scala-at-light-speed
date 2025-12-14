package com.rockthejvm

import scala.util.{Try, Success, Failure}
import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global

object Advanced extends App {
  // Lazy evaluation
  // lazy values are evaluated only when they are used.
  lazy val aLazyValue = 2 + 3
  lazy val aLazyValueWithSideEffects = {
    println("I'm lazy")
    42
  }
  print("side effects are not evoked, yet")
  println(aLazyValue)
  println(aLazyValueWithSideEffects)
  // side effects are evoked, because the value is used.
  // lazy values are useful in some infinite collections and other rare use cases.
  
  // "pseudo-collections": Option, Try 
  def methodWhichCanReturnNull(): String = "Hello, Scala"
  val anOption = Option(methodWhichCanReturnNull()) 
  // You can think of an Option as a collection with 0 or 1 elements.
  // [?] What's the differece between None, Nil and null in Scala?

  println(s"The type of anOption is: ${anOption.getClass}")
  val processedString = anOption match {
    case Some(string: String) => s"I have obtained a valid string: $string" // This is a type mismatch error, because anOption is an Option[String], not a String.
    case None => "I obtained nothing"
  }

  println(processedString)
  // You can also operate with map, flatMap, filter, etc.

  def methodWhichCanThrowException(): String = throw new RuntimeException("I'm a runtime exception")
  try {
    methodWhichCanThrowException()
  } catch {
    case e: RuntimeException => println("I caught a runtime exception")
    case e: Exception => println("I caught a regular exception")
  }
  
   val aTry = Try(methodWhichCanThrowException())
  // Try is a pseudo-collection that can contain a value or an exception.
  val processedTry = aTry match {
    case Success(value) => s"I have obtained a valid string: $value"
    case Failure(exception) => s"I caught an exception: $exception"
  }

  /**
   * Evalulate something on another thread (Async Programming)
   */
  // this did not compile before importing the implicit global execution context
  val aFuture = Future{
    println("Loading...")
    Thread.sleep(1000)
    println("I have computed a value")
    
    47
  }
  // The globla value can be though of as a collection of threads in which we can run concurrent code.
  // Future is a pseudo-collection which can contain a value when evaulated.
  // Future is a monad, a monad is a functional programming construct that allows you to chain operations on a value.

  /**
   * Implicits
   */
  // Implicit arguments
  def aMethodWithImplicitArgs(implicit arg: Int) = arg + 1
  implicit val anImplicitInt = 42
  println(aMethodWithImplicitArgs) // 43
  // Scala will look for an implicit value with the type of the argument in the scope.

  // implicit conversions
  implicit class MyRichInteger(n: Int) {
    def isEven: Boolean = n % 2 == 0
  }
  println(23.isEven)
  // Scala will look for an implicit conversion with the type of the argument in the scope.
  // use implicit conversion with caution, it can lead to code that is hard to understand and debug.  
}
