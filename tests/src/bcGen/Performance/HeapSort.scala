package bcGen.Performance

object HeapSort:
  private final val T = 100
  private final val OUTER_REPEAT = 100
  private final val INNER_REPEAT = 4
  private final val N = 4096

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

  private def benchmark[T](values: Array[T], cmp: TotalOrdering[T], maxValue: T): Unit =
    val queue = new PriorityQueue[T](using cmp)
    var repeat = 0
    while repeat < INNER_REPEAT do
      var i = 0
      while i < N do
        queue.enqueue(values(i))
        i += 1

      var last = maxValue
      while queue.nonEmpty do
        val current = queue.dequeue()
        if cmp.lt(last, current) then
          println(s"Error: heap order violated")
          return
        last = current
      repeat += 1

  @main def runHeapSortMono(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntOrdering, Int.MaxValue)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1
  @main def runHeapSortMega(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntOrdering, Int.MaxValue)
        benchmark[Short](shortValues, new ShortOrdering, Short.MaxValue)
        benchmark[Long](longValues, new LongOrdering, Long.MaxValue)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1
