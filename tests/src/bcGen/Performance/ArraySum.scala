package bcGen.Performance

object ArraySum {
  private final val T = 100
  private final val OUTER_REPEAT = 100
  private final val INNER_REPEAT = 1000
  private final val N = 1000

  val intArray: Array[Int] =
    val result = new Array[Int](N)
    var i = 0
    while i < N do
      result(i) = i
      i += 1
    result
  val longArray: Array[Long] =
    val result = new Array[Long](N)
    var i = 0
    while i < N do
      result(i) = i.toLong
      i += 1
    result
  val doubleArray: Array[Double] =
    val result = new Array[Double](N)
    var i = 0
    while i < N do
      result(i) = i.toDouble
      i += 1
    result
  val expectedSum: Int = INNER_REPEAT * 499500

  private def benchmark[T](base: T, arr: Array[T], adder: BinaryOp[T]): T = {
    val container = new ArrayContainer[T](arr)
    var s = base
    var i = 0
    while (i < INNER_REPEAT) {
      s = adder.apply(s, container.reduce(adder))
      i += 1
    }
    s
  }

  @main def runArraySumMono(): Unit = {
    var t = 1
    while (t <= T) {
      val startTime = System.nanoTime()
      var r = 0
      while (r < OUTER_REPEAT) {
        val intResult = benchmark[Int](0, intArray, new IntAddition)
        if (intResult != expectedSum) {
          println(s"Error: intResult=$intResult")
        }
        r += 1
      }
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1
    }
  }

  @main def runArraySumMega(): Unit = {
    var t = 1
    while (t <= T) {
      val startTime = System.nanoTime()
      var r = 0
      while (r < OUTER_REPEAT) {
        val intResult = benchmark[Int](0, intArray, new IntAddition)
        if intResult != expectedSum then
          println(s"Error: intResult=$intResult")
        val longResult = benchmark[Long](0, longArray, new LongAddition)
        if longResult != expectedSum then
          println(s"Error: longResult=$longResult")
        val doubleResult = benchmark[Double](0, doubleArray, new DoubleAddition)
        if doubleResult != expectedSum then
          println(s"Error: doubleResult=$doubleResult")
        r += 1
      }
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1
    }
  }
}
