package com.kfintech.dataexpert.utilities

object Recursion1 extends App{

  def factorial (n:Int):Int = {
    if(n<=1) 1
    else {
      println("computing factorial of " + n + " first requires fatcorial of " + (n-1))

    val result = n* factorial(n-1)
    println("Computed factorial of" + n)
    result
    }
  }
  println(factorial(10))
}
