package info.gianlucacosta.twobinmanager.sdk.server.messages.solutions

import java.util.UUID

import info.gianlucacosta.twobinmanager.sdk.server.messages.TwoBinManagerResult

case class SolutionsUploadResult(
                                  requestMessageId: UUID,
                                  errorMessage: Option[String]
                                ) extends TwoBinManagerResult
