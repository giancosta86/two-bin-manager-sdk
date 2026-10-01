package info.gianlucacosta.twobinmanager.sdk

import info.gianlucacosta.twobinpack.core.Solution

import scalafx.scene.chart.Chart

package object analytics {
  /**
    * Generic intermediate cache used to share partial results
    * between different analytics dimensions
    */
  type IntermediateCache =
    Map[String, Any]


  /**
    * Pure function receiving a sequence of solutions
    * and an intermediate cache and returning:
    *
    * <ul>
    * <li>
    * A chart, if its data could be computed, or None
    * </li>
    *
    * <li>
    * The updated version of the intermediate cache
    * </li>
    * </ul>
    */
  type ChartRetriever =
    (Iterable[Solution], IntermediateCache) => (Option[Chart], IntermediateCache)
}
