package info.gianlucacosta.twobinmanager.sdk.server.messages.solutions

import java.io.StringWriter
import java.util.UUID

import info.gianlucacosta.twobinmanager.sdk.server.messages.TwoBinManagerRequest
import info.gianlucacosta.twobinpack.core.Solution
import info.gianlucacosta.twobinpack.io.csv.v2.SolutionCsvWriter2

/**
  * Message uploading solutions to the server
  *
  * @param messageId    The message unique identifier
  * @param solutionsCsv The CSV string (in the format created by TwoBinKernel) of the solution
  */
case class SolutionsUploadRequest(
                                   messageId: UUID,
                                   solutionsCsv: String
                                 ) extends TwoBinManagerRequest {
  def this(messageId: UUID, solutions: Iterable[Solution]) =
    this(
      messageId,
      solutionsCsv = {
        val stringWriter =
          new StringWriter

        val solutionsCsvWriter =
          new SolutionCsvWriter2(
            stringWriter
          )

        try {
          solutions.foreach(solutionsCsvWriter.writeSolution)
        } finally {
          solutionsCsvWriter.close()
        }

        stringWriter.toString
      }
    )
}