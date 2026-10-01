package info.gianlucacosta.twobinmanager.sdk.generators

import javafx.stage.Stage

import info.gianlucacosta.twobinpack.io.repositories.ProblemRepository

/**
  * Problem generator
  */
trait ProblemGenerator {
  /**
    * Creates one or more problems, saving them to a ProblemRepository.
    *
    * <b>Please, note</b>: this method runs <strong>on the GUI thread</strong> -
    * therefore, computationally-intensive operations should be carried out in a suitable
    * background thread
    *
    * @param previousStage     The previous stage. Very useful if the generator's GUI is
    *                          implemented via a StackedStage
    * @param problemRepository The underlying problem repository.
    *                          Most probably, one should only use its <i>add()</i> method here
    */
  def generate(previousStage: Stage, problemRepository: ProblemRepository): Unit

  /**
    * The generator's name
    *
    * @return
    */
  def name: String

  override def toString: String =
    name
}
