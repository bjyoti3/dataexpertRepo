//package com.kfintech.dataexpert.utilities
//
////import com.test.Compute.{normalizeDateColumns, prettifyColNames}
//import org.apache.spark.sql.SparkSession
//import org.apache.spark.sql.functions.col
//
//object sampletest{
//  def main(args:Array[String]): Unit={
//    val spark = SparkSession.builder()
//      .master("local[*]")
//      .appName("test")
//      .config("spark.sql.sources.partitionOverwriteMode", "dynamic")
//      .config("spark.sql.parquet.writeLegacyFormat", "true")
//      .config("spark.sql.legacy.parquet.int96RebaseModeInWrite", "LEGACY")
//      .getOrCreate()
//
//    val DF = spark.read.option("header", value = true).option("delimiter", "|").csv("MFSD247_AADHAAR_FL.csv")
//
//    DF.show()
//
//    // Prettify Column Name
//    val prettyDF = prettifyColNames(DF)
//
//    val finalDF = prettyDF.withColumn("arn", col("dist_ria_code")).withColumnRenamed("reportdate", "ingestion_date").drop("op", "cdc_timestamp", "reporttimestamp", "ar_h_stream_position", "ar_h_timestamp", "ar_h_commit_timestamp", "ar_h_change_seq")
//
//    finalDF.repartition(1).write.mode("overwrite").partitionBy("arn", "ingestion_date").parquet("MFSD247_AADHAAR")
//
//    val noData = finalDF.limit(0)
//
//    noData.show()
//
//    noData.repartition(1).write.mode("overwrite").parquet("MFSD247_AADHAAR_NODATA")
//  }
//}
//
