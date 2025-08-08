package com.kfintech.dataexpert.utilities

object CallbyNameValue extends App{

  def calledByName(x:Long): Unit = {
    println("call by Name :" + x)
    println("call by Name :" + x)
  }

  def calledByValue(x: =>Long): Unit = {
    println("call by Value :"  + x)
    println("call by Value :"  + x)


    // 1. =============================
    val donutType = "Glazed Donut"
    donutType match {
      case "Glazed Donut" => println("Very tasty")
      case "Plain Donut" => println("Tasty")
    }
    // 2. =============================

    println("\nStep 3: Pattern matching using the wildcard operator")
    val tasteLevel2 = donutType match {
      case "Glazed Donut" => "Very tasty"
      case "Plain Donut" => "Tasty"
      case _ => "Tasty"
    }
    println(s"Taste level of $donutType = $tasteLevel2")

    // 3. ===============================
    val tasteLevel3 = donutType match
    {
      case "Glazed Donut" | "Strawberry Donut" => "Very tasty"
      case "Plain Donut" => "Tasty"
      case _ => "Tasty"
    }
    println(s"Taste level of $donutType = $tasteLevel3")
    // 4. ===============================

    println("\nStep 5; Pattern matching and using if expressions in the case clause")
    val tasteLevel4 = donutType match {
      case donut if (donut.contains("Glazed") || donut.contains("Strawberry")) => "Veryyyy tasty"
      case "Plain Donut"  => "Tasty"
      case _  => "Tasty"
    }
    println(s"Taste level of $donutType = $tasteLevel4")

    //5. ===============================
    println("\nStep 6: Pattern matching by types")
    val priceOfDonut: Any = 2.50
    val priceType = priceOfDonut match {
      case price: Int => "Int"
      case price: Double => "Double"
      case price: Float => "Float"
      case price: String => "String"
      case price: Boolean => "Boolean"
      case price: Char => "Char"
      case price: Long => "Long"
    }
    println(s"Donut price type = $priceType")

  }
  calledByName(System.nanoTime())
  calledByValue(System.nanoTime())

}
