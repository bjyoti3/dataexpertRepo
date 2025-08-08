package com.kfintech.dataexpert.utilities

object Recursion extends App{
  //This way of writing recursion function gives stack overflow error.
  def factorial(n:Int): Int =
    if(n<=1) 1
    else {
      println("Computing Factorial of " +n + ", I first need factorial of " + (n-1))
      val result =n*factorial(n-1)
      println("Computed Factorial of " + n)
      result

    }
  println(factorial(5000))//Errors out fwihch


  //This way of writing recursion function works with large number.

  def anotherFactorial(num4:Int):Int={
    def factHelper(x:Int,accumulator:Int):Int =
      if(x<=1) accumulator
      else factHelper(num4-1,num4*accumulator) // TAIL RECURSION

    factHelper(num4,1)
  }
}
