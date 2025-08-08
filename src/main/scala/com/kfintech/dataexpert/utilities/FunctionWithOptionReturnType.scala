//package com.kfintech.dataexpert.utilities
//
//object FunctionWithOptionReturnType extends App {
//
//  //1. How to define a function which returns an Option of type String
//
//  println(s"Step 1: Define a function which returns an Option of type String")
//
//  def dailyCouponCode(): Option[String] = {
//    // look up in database if we will provide our customers with a coupon today
//    val couponFromDb = "COUPON_1234"
//    // Option(couponFromDb).filter(_.)
//
//
//    // 2. How to call function with Option return type using getOrElse
//
//    println(s"\nStep 2: Call function with Option return type using getOrElse")
//    val todayCoupon: Option[String] = dailyCouponCode()
//    println(s"Today's coupon code = ${todayCoupon.getOrElse("No Coupon's Today")}")
//
//    //When using getOrElse() function, you need to also provide a default value which in our case will be "No Coupon's Today".
//
//    // 3. How to call a function with Option return type using pattern matching
//
//    println(s"\nStep 3: Call function with Option return type using pattern matching")
//    dailyCouponCode() match {
//      case Some(couponCode) => println(s"Today's coupon code = $couponCode")
//      case None => println(s"Sorry there is no coupon code today!")
//
//        println("Step 1: How to initialize a Sequence of donuts")
//        val donuts: Seq[String] = Seq("Plain", "Strawberry", "Glazed")
//        println(s"Elements of donuts1 = $donuts")
//    }
//  }
//}