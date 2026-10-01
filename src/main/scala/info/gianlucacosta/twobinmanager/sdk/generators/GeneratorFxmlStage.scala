package info.gianlucacosta.twobinmanager.sdk.generators

import javafx.scene.Parent
import javafx.stage.Stage

import info.gianlucacosta.helios.fx.dialogs.InputDialogs
import info.gianlucacosta.helios.fx.scene.fxml.FxmlScene
import info.gianlucacosta.helios.fx.stage.StackedStage
import info.gianlucacosta.twobinpack.io.repositories.ProblemRepository

import scalafx.Includes._
import scalafx.stage.WindowEvent

/**
  * Generic stage for visually setting up a problem generator
  *
  * @param controllerClass   The class of the controller underlying the scene
  * @param previousStage     The previous window - which is internally used as this is a StackedStage
  * @param problemRepository The problem repository
  * @param stageTitle        The stage title
  * @tparam TController The type of the underlying controller
  * @tparam TRootNode   The type of the root node in the FXML. It usually belong to the javafx.** package tree
  */
abstract class GeneratorFxmlStage[TController <: GeneratorFxmlController, TRootNode <: Parent](
                                                                                                controllerClass: Class[TController],
                                                                                                val previousStage: Stage,
                                                                                                problemRepository: ProblemRepository,
                                                                                                stageTitle: String
                                                                                              ) extends StackedStage {
  title =
    stageTitle

  maximized =
    true


  scene =
    new FxmlScene[TController, TRootNode](controllerClass) {
      override protected def preInitialize(): Unit = {
        controller.problemRepository =
          problemRepository

        controller.stage =
          GeneratorFxmlStage.this

        controller.scene =
          this
      }
    }


  handleEvent(WindowEvent.WindowCloseRequest) {
    (event: WindowEvent) => {
      if (!canClose) {
        event.consume()
      }
    }
  }


  private def canClose: Boolean =
    InputDialogs.askYesNoCancel(
      "Return to the main screen without saving?"
    ).contains(true)
}
