package com.kfintech.dataexpert.utilities

object Functions extends App {

  //1. How to define and use a function which has no parameters and has a return type

  println("How to define and use a function which has no parameters and has a return type")

  def favouriteDonut():String ={
    "Glazed Donut"
  }
  val myFavoriteDonut= favouriteDonut()
  println(s"My Favourite Donut is $myFavoriteDonut")

  // 1. How to define and use a function with no parenthesis

  def leastfavoriteDonut= "Plain Donut"
  println(s"My least favourite donut is $leastfavoriteDonut")

  // 3. How to define and use a function with no return type
  def printDonutSalesReport(): Unit = {
    println("Printing donut sales report... done!")
  }
  printDonutSalesReport()
  }