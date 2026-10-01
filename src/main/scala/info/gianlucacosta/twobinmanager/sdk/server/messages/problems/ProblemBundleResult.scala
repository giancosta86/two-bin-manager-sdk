package info.gianlucacosta.twobinmanager.sdk.server.messages.problems

import java.io.{BufferedReader, StringReader}
import java.util.UUID

import info.gianlucacosta.twobinmanager.sdk.server.messages.TwoBinManagerResult
import info.gianlucacosta.twobinpack.core.ProblemBundle
import info.gianlucacosta.twobinpack.io.bundle.ProblemBundleReader

/**
  * Message returning an XML-serialized problem bundle
  *
  * @param requestMessageId The unique identifier of the request message
  * @param problemBundleXml The XML-serialized problem bundle
  */
case class ProblemBundleResult(
                                requestMessageId: UUID,
                                problemBundleXml: String
                              ) extends TwoBinManagerResult {
  /**
    * The problem bundle described by this message
    */
  lazy val problemBundle: ProblemBundle = {
    val problemBundleReader =
      new ProblemBundleReader(
        new BufferedReader(
          new StringReader(
            problemBundleXml
          )
        )
      )


    try {
      problemBundleReader.readProblemBundle()
    } finally {
      problemBundleReader.close()
    }
  }
}
