
import org.apache.log4j.{Level, Logger}
import com.kfintech.dataexpert.utilities.Add
import org.apache.spark.sql.SparkSession

import java.beans.Expression
/*

object Main {
  def main(args: Array[String]): Unit = {
    //println("Hello world!")

    val spark = SparkSession
      .builder()
      .appName("Data Expert")
      .config()
      .getOrCreate()
    runBasicDataFrameExample(spark)

    spark.stop()
  }

  private def runBasicDataFrameExample(spark: SparkSession): Unit = {
    // $example on:create_df$
    val df = spark.read.json("examples/src/main/resources/people.json")
    // Displays the content of the DataFrame to stdout
    df.show()
  }
}
*/


import java.time.format.DateTimeFormatter
import java.time.LocalDate

object Main {
  Logger.getLogger("org").setLevel(Level.INFO)
  val log: Logger = org.apache.log4j.LogManager.getLogger("Spark ETL Log")
  log.setLevel(Level.INFO)

  def main(args: Array[String]): Unit = {
    // Define the input date formats
    val x = 1+2
    println("value of x is : "+x)

    println (2+3+4)

    // == != > >= < <=

    print(!(1==x))

    // ! && ||

    var avar =2
    avar +=2
    println(avar)

    //instructions - means doing something
    // expressions - computes a value

    // if expression

    val acondition= true
    val aconditionvalue =if(acondition) 5 else 3 //if Expression
    println(aconditionvalue)
    println(if(acondition)5 else 3)
    println(1+3 )

    var i=0

    while(i<10) {
      println("values is " +i)
      i+=1
    }

    //Everything in Scala is an Expression

    val aweirdvalue = (avar =3) // Unit is equiv to Void in Scala
    println(aweirdvalue)
    // code block
    val acodeblock ={

      val y=2
      val z=y+1
      if(z>2) "hello" else "world"
    }
    //val anothervalue =


    /* val inputFormats = List(
       DateTimeFormatter.ofPattern("yyyy-MM-dd"),
       DateTimeFormatter.ofPattern("dd-MM-yyyy"),
       DateTimeFormatter.ofPattern("yyyy/MM/dd"),
       DateTimeFormatter.ofPattern("dd/MM/yyyy")
     )
     // Define the desired output date format
     val outputFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy")

     // Example input dates
     val inputDates = List("2024-05-29", "29-05-2024","2024/12/02","29/02/2024")

     // Function to parse and format dates
     def formatDate(dateString: String): Option[String] = {
       inputFormats.flatMap { formatter =>
         try {
           val parsedDate = LocalDate.parse(dateString, formatter)
           Some(parsedDate.format(outputFormat))
         } catch {
           case _: Exception => None
         }
       }.headOption
     }

     // Format input dates and print the results
     inputDates.foreach { date =>
       val formattedDate = formatDate(date)
       formattedDate match {
         case Some(result) => println(s"Original Date: $date, Formatted Date: $result")
         case None => println(s"Could not parse date: $date")
       }
     }*/

  }

}
