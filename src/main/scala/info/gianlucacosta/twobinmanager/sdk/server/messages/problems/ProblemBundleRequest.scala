package info.gianlucacosta.twobinmanager.sdk.server.messages.problems

import java.util.UUID

import info.gianlucacosta.twobinmanager.sdk.server.messages.TwoBinManagerRequest

/**
  * Message requesting a problem bundle
  *
  * @param messageId The message's unique id
  */
case class ProblemBundleRequest(
                                 messageId: UUID
                               ) extends TwoBinManagerRequest
