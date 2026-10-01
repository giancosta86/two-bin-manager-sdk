package info.gianlucacosta.twobinmanager.sdk.io

import java.io.{PrintWriter, Writer}

/**
  * PrintWriter providing useful formatting methods
  *
  * @param targetWriter The decorated writer
  */
class OutputWriter(targetWriter: Writer) extends PrintWriter(targetWriter) {
  /**
    * Prints a header (semantically similar to H1 in HTML)
    *
    * @param header The header text
    */
  def printHeader(header: String): Unit = {
    println("=" * header.length)
    println(header)
    println("=" * header.length)
    println()
  }


  /**
    * Prints a subheader (semantically similar to H2 in HTML)
    *
    * @param subHeader
    */
  def printSubHeader(subHeader: String): Unit = {
    println("-" * subHeader.length)
    println(subHeader)
    println("-" * subHeader.length)
    println()
  }

  /**
    * Prints an outcome string using a dedicated format
    *
    * @param outcome The outcome string
    */
  def printOutcome(outcome: String): Unit = {
    println(s"*** ${outcome} ***")
  }


  /**
    * Prints an exception, also showing its stacktrace
    *
    * @param exception The exception
    */
  def printException(exception: Exception): Unit = {
    printOutcome(s"EXCEPTION - ${exception.getClass.getSimpleName}")

    exception.printStackTrace(this)
  }
}
