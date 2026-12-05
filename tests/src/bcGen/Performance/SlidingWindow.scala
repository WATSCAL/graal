package bcGen.Performance

object SlidingWindow:
  private final val T = 100
  private final val OUTER_REPEAT = 100
  private final val INNER_REPEAT = 100
  private final val N = 4096
  private final val WINDOW_SIZE = 128

  private val shortValues =
    val result = new Array[Short](N)
    var i = 0
    while i < N do
      result(i) = ((i * 1103515245L + 12345L) & 0x7fffL).toShort
      i += 1
    result

  private val intValues =
    val result = new Array[Int](N)
    var i = 0
    while i < N do
      result(i) = ((i * 1103515245L + 12345L) & 0x7fffL).toInt
      i += 1
    result

  private val longValues =
    val result = new Array[Long](N)
    var i = 0
    while i < N do
      result(i) = (i * 1103515245L + 12345L) & 0x7fffL
      i += 1
    result

  private val expectedXorSum =
    var result: Short = 0
    var windowStart = 0
    while windowStart + WINDOW_SIZE <= N do
      var maximum = Short.MinValue
      var i = windowStart
      while i < windowStart + WINDOW_SIZE do
        if shortValues(i) > maximum then maximum = shortValues(i)
        i += 1
      result = (result ^ maximum).toShort
      windowStart += 1
    result

  private def benchmark[T](values: Array[T], xorOp: BinaryOp[T], cmp: TotalOrdering[T], base: T, expected: T): Unit =
    var repeat = 0
    val queue = new MaxQueue[T](WINDOW_SIZE + 1)(using cmp)
    while repeat < INNER_REPEAT do
      queue.clear()
      var checksum = base
      var i = 0
      while i < N do
        queue.enqueue(values(i))
        if i >= WINDOW_SIZE then
          queue.dequeue(values(i - WINDOW_SIZE))
        if i >= WINDOW_SIZE - 1 then
          checksum = xorOp.apply(checksum, queue.getMax)
        i += 1
      if !cmp.equiv(checksum, expected) then
        println(s"Checksum error")
        return
      repeat += 1

  @main def runSlidingWindowMono(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntXor, new IntOrdering, 0, expectedXorSum.toInt)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1

  @main def runSlidingWindowMega(): Unit =
    var t = 1
    while t <= T do
      val startTime = System.nanoTime()
      var r = 0
      while r < OUTER_REPEAT do
        benchmark[Int](intValues, new IntXor, new IntOrdering, 0, expectedXorSum.toInt)
        benchmark[Short](shortValues, new ShortXor, new ShortOrdering, 0, expectedXorSum)
        benchmark[Long](longValues, new LongXor, new LongOrdering, 0, expectedXorSum.toLong)
        r += 1
      val duration = System.nanoTime() - startTime
      println(s"round $t: ${duration / 1000}us")
      t += 1