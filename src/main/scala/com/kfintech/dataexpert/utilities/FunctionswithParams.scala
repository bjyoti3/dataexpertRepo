package com.kfintech.dataexpert.utilities

object FunctionswithParams extends App{

  //1. How to define function with parameters
  println("Step 1: How to define function with parameters")
  def calculateDonutCost(donutName: String, quantity: Int): Double = {
    println(s"Calculating cost for $donutName, quantity = $quantity")

              // make some calculations ...
    2.50 * quantity
  }

  // 2. How to call a function with parameters
  val calculateDonutFinalCost = calculateDonutCost("GlazedDonut",10)
  println(s"Total cost of donuts = $calculateDonutFinalCost")

  //3. How to add default values to function parameters
  println("\nStep 3: How to add default values to function parameters")
  def calculateDonutCost2(donutName:String,quantity: Int, couponCode:String="NO CODE"):Double ={
    println(s"Calculating cost for $donutName , quantity =$quantity,couponCode=$couponCode")
    2.50*quantity
  }

  //4. How to call a function with parameters that has default values
  println("\nStep 4: How to call a function with parameters that has default values")
  val totalCostWithDiscount = calculateDonutCost2("Glazed Donut", 4, "COUPON_12345")
  val totalCostWithoutDiscount = calculateDonutCost2("Glazed Donut", 4)
  println(s"\ntotal Cost With Discount $totalCostWithDiscount")
  println(s"\ntotal Cost Without Discount $totalCostWithoutDiscount")

  //1. How to define an Option in a function parameter
  println("Step 1: How to define an Option in a function parameter ")
  def calculateDonutCost(donutName:String,quantity:Int,couponCode:Option[String]):Double={
    println(s"Calculating cost for $donutName,quantity=$quantity")
    couponCode match {
      case Some(coupon) =>
        val discount = 0.1
        val totalcost = 2.50 * quantity * (1-discount)
        totalcost

      case None => 2.50 * quantity
    }
  }
  //2. How to call a function which has an Option parameter
    println("\nStep 2: How to call a function which has an Option parameter")
    println(s"""Total cost =${calculateDonutCost("Glazed Donut",5,None)}""")

  //3. How to assign a default value to an Option parameter
  println("\nStep 3: How to assign a default value to an Option parameter")
  def calculateDonutCostWithDefaultOptionValue(donutName:String,quantity:Int,couponCode:Option[String]=None):Double={
    println(s"Calculating cost for $donutName, quantity = $quantity")
    couponCode match{
      case Some(coupon)=>
        val discount = 0.1
        val totalcost = 2.50 * quantity * (1 - discount)
        totalcost

      case _=> 2.50* quantity
    }

  }
  //4. How to call a function whose Option parameter has a default value
  println("\nStep 4: How to call a function which has an Option parameter with a default value")
  println(s"""Total cost =${calculateDonutCostWithDefaultOptionValue("Glazed Donut",10)}""")
  println(s"""Total cost with discount = ${calculateDonutCostWithDefaultOptionValue("Glazed Donut", 10,Some("COUPON_1234"))}""")




}
