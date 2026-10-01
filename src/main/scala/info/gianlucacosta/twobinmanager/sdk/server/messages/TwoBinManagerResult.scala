package info.gianlucacosta.twobinmanager.sdk.server.messages

import java.util.UUID

/**
  * Generic result message returned by TwoBinManager's server
  */
trait TwoBinManagerResult {
  /**
    * Unique identifier of the request message
    */
  def requestMessageId: UUID
}
