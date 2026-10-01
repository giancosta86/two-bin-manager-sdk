package info.gianlucacosta.twobinmanager.sdk.analytics.filteringby.framemode

import info.gianlucacosta.twobinpack.core.Solution

import scalafx.collections.ObservableBuffer
import scalafx.scene.chart.XYChart.Series
import scalafx.scene.chart.{LineChart, NumberAxis, XYChart}

/**
  * Provider filtering by frame mode and computing the average target after grouping by a Number property.
  *
  * It also automatically creates a LineChart.
  *
  * @param groupingPropertyName The name of the property; shown in the dimension label and available when creating the chart
  * @param groupingFunction     The function that actually groups solutions in every subset
  */
abstract class AverageTargetNumberGroupingProvider(
                                                    groupingPropertyName: String,
                                                    groupingFunction: (Solution) => Number
                                                  ) extends AverageTargetProvider[Number](groupingPropertyName, groupingFunction) {
  override protected def createChart(averageMap: Map[Number, Double], averageSeries: Series[Number, Number]): XYChart[Number, Number] = {
    val xAxis =
      new NumberAxis {
        label =
          groupingPropertyName
      }

    val yAxis =
      new NumberAxis {
        label =
          "Target"
      }

    LineChart(
      xAxis,
      yAxis,
      ObservableBuffer(averageSeries)
    )
  }
}
