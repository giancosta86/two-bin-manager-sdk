package info.gianlucacosta.twobinmanager.sdk.server.messages

import java.util.UUID

/**
  * Generic request message for TwoBinManager's server
  */
trait TwoBinManagerRequest {
  /**
    * The unique identifier for the message
    */
  def messageId: UUID
}
