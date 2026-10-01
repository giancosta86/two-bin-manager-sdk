package info.gianlucacosta.twobinmanager.sdk.analytics

/**
  * Analytics plugin, providing a map of <em>analytics dimensions</em>:
  * an analytics dimension includes a descriptive string and the related
  * function creating a chart
  */
trait AnalyticsProvider {
  /**
    * This method must return a <b>Map[String, ChartRetriever]</b>, where:
    *
    * <ul>
    * <li>
    * <b>String</b> represents a description of the analytics dimension - a label that will
    * be shown and that the user can choose
    * </li>
    *
    * <li>
    * <b>ChartRetriever</b> is a function that is lazily invoked whenever
    * the corresponding label is chosen for the first time; the value is then
    * cached
    * </li>
    * </ul>
    *
    * <b>Please note:</b> you should <strong>not</strong> assume being on the FX thread:
    * it is definitely suggested to employ utilities such as <i>Platform.runLater</i>.
    *
    * @return A map (even empty, but never null) of Label string -> ChartRetriever
    */
  def analyticsDimensions: Map[String, ChartRetriever]
}
