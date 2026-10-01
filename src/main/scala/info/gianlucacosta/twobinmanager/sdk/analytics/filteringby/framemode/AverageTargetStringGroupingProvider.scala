package info.gianlucacosta.twobinmanager.sdk.analytics.filteringby.framemode

import info.gianlucacosta.twobinpack.core.Solution

import scalafx.collections.ObservableBuffer
import scalafx.scene.chart.XYChart.Series
import scalafx.scene.chart.{BarChart, CategoryAxis, NumberAxis, XYChart}

/**
  * Provider filtering by frame mode and computing the average target after grouping by a String property.
  *
  * It also automatically creates a BarChart.
  *
  * @param groupingPropertyName The name of the property; shown in the dimension label and available when creating the chart
  * @param groupingFunction     The function that actually groups solutions in every subset
  */
abstract class AverageTargetStringGroupingProvider(
                                                    groupingPropertyName: String,
                                                    groupingFunction: (Solution) => String
                                                  ) extends AverageTargetProvider[String](
  groupingPropertyName,
  groupingFunction
) {
  override protected def createChart(averageMap: Map[String, Double], averageSeries: Series[String, Number]): XYChart[String, Number] = {
    val xAxis =
      new CategoryAxis {
        label =
          groupingPropertyName
      }

    val yAxis =
      new NumberAxis {
        label =
          "Target"
      }


    BarChart(
      xAxis,
      yAxis,
      ObservableBuffer(averageSeries)
    )
  }
}