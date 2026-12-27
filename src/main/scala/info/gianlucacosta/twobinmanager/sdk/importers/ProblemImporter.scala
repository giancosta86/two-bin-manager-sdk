package info.gianlucacosta.twobinmanager.sdk.importers

import info.gianlucacosta.twobinmanager.sdk.io.OutputWriter
import info.gianlucacosta.twobinpack.core.Problem
import info.gianlucacosta.twobinpack.io.repositories.{ProblemRepository, SolutionRepository}

import java.nio.file.Path

/**
  * Generic importer simplifying the import of one or more problems
  */
abstract class ProblemImporter extends Importer {
  /**
    * Extracts problems from the given file.
    *
    * Catching exceptions is not required, as it's already done by the framework.
    *
    * @param file         The source file
    * @param outputWriter The writer used for logging
    * @return A set of problems
    */
  protected def readProblems(file: Path, outputWriter: OutputWriter): Set[Problem]

  override def importFile(
                           file: Path,
                           outputWriter: OutputWriter,
                           problemRepository: ProblemRepository,
                           solutionRepository: SolutionRepository
                         ): Unit = {
    try {
      val problems: Set[Problem] =
        readProblems(file, outputWriter)

      problems.foreach(problem => {
        outputWriter.printSubHeader(s"Problem: ${problem.name}")

        try {
          val existingProblemOption =
            problemRepository.findByName(problem.name)

          existingProblemOption match {
            case Some(existingProblem) =>
              if (existingProblem == problem) {
                outputWriter.printOutcome("The problem is already in the DB")
              } else {
                outputWriter.printOutcome(s"A different problem named '${problem.name}' is in the DB")
              }

            case None =>
              problemRepository.add(problem)
              outputWriter.printOutcome("Problem successfully imported")
          }
        } catch {
          case ex: Exception =>
            outputWriter.printException(ex)
        }

        outputWriter.println()
      })
    } catch {
      case ex: Exception =>
        outputWriter.printException(ex)
        outputWriter.println()
    }
  }
}
