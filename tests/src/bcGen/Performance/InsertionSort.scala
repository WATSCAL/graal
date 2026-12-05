package bcGen.Performance

object InsertionSort:
  private final val T = 100
  private final val OUTER_REPEAT = 100
  private final val N = 1024

  private val intValues =
    val result = new Array[Int](N)
    var i = 0
    while i < N do
      result(i) = ((i * 1103515245L + 12345L) & 0x7fffffffL).toInt
      i += 1
    result

  private val shortValues =
    val result = new Array[Short](N)
    var i = 0
    while i < N do
      result(i) = ((i * 1103515245L + 12345L) & 0x7fffL).toShort
      i += 1
    result

  private val longValues =
    val result = new Array[Long](N)
    var i = 0
    while i < N do
      result(i) = i * 1103515245L + 12345L
      i += 1
    result
  
  private def insertionSort[T](arr: Array[T])(using cmp: TotalOrdering[T]): Array[T] =
    val len = arr.size
    val result = new Array[T](len)
    var i = 0
    while i < len do
      result(i) = arr(i)
      i += 1
    i = 0
    while i < len do
      var j = i + 1
      while j < len do
        if cmp.lt(result(j), result(i)) then
          val tmp = result(i)
          result(i) = result(j)
          result(j) = tmp
        j += 1
      i += 1
    result

  private def benchmark[T](values: Array[T], cmp: TotalOrdering[T], minValue: T): Unit =
    val sorted = insertionSort(values)(using cmp)

    var last = minValue
    var i = 0
    while i < N do
      val current = sorted(i)
      if cmp.lt(current, last) then
        println(s"Wrong order")
        return
      last = current
      i += 1

  @main def runInsertionSortMono(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntOrdering, Int.MinValue)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1

  @main def runInsertionSortMega(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntOrdering, Int.MinValue)
        benchmark[Short](shortValues, new ShortOrdering, Short.MinValue)
        benchmark[Long](longValues, new LongOrdering, Long.MinValue)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1