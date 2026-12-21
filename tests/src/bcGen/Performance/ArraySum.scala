package bcGen.Performance

object ArraySum {
  private final val T = 100
  private final val REPEAT = 100000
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
  val expectedSum: Int = 499500

  def reduce[T](arr: Array[T], fn: BinaryOp[T]): T =
    var state = arr(0)
    var i = 1
    val length = arr.length
    while (i < length) {
      state = fn.apply(state, arr(i))
      i += 1
    }
    state

  private def benchmark[T](arr: Array[T], adder: BinaryOp[T]): T =
    reduce(arr, adder)

  @main def runArraySumMono(): Unit = {
    var t = 1
    while (t <= T) {
      val startTime = System.nanoTime()
      var r = 0
      while (r < REPEAT) {
        val intResult = benchmark[Int](intArray, new IntAddition)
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
      while (r < REPEAT) {
        val intResult = benchmark[Int](intArray, new IntAddition)
        if intResult != expectedSum then
          println(s"Error: intResult=$intResult")
        val longResult = benchmark[Long](longArray, new LongAddition)
        if longResult != expectedSum then
          println(s"Error: longResult=$longResult")
        val doubleResult = benchmark[Double](doubleArray, new DoubleAddition)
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
