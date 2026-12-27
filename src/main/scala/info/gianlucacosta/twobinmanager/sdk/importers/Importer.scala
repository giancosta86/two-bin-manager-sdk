package info.gianlucacosta.twobinmanager.sdk.importers

import info.gianlucacosta.twobinmanager.sdk.io.OutputWriter
import info.gianlucacosta.twobinpack.io.repositories.{ProblemRepository, SolutionRepository}

import java.nio.file.Path

/**
  * Generic file-import process - in particular, it can be used to import
  * external problem/solution formats.
  *
  * <b>Please, note</b>: importers do <strong>NOT</strong> run on the GUI thread,
  * therefore requesting user input via GUI elements (e.g., dialogs) requires tools such as
  * Platform.runLater
  */
trait Importer {
  /**
    * Tests whether the importer supports a file
    *
    * @param file The file that should be imported
    * @return true if the importer can import the file - which will cause importFile() to be
    *         invoked by the framework
    */
  def canImport(file: Path): Boolean

  /**
    * Actually imports a file
    *
    * @param file               The file to import
    * @param outputWriter       A dedicated log writer
    * @param problemRepository  A problem repository
    * @param solutionRepository A solution repository
    */
  def importFile(
                  file: Path,
                  outputWriter: OutputWriter,
                  problemRepository: ProblemRepository,
                  solutionRepository: SolutionRepository
                ): Unit
}
