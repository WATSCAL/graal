package bcGen.Performance

object QuickSort:
  private final val T = 100
  private final val OUTER_REPEAT = 100
  private final val N = 8192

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
  
  private def recursiveQuickSort[T](using ordering: TotalOrdering[T])(arr: Array[T], l: Int, r: Int): Unit =
    if l < r then
      val pivot = arr(l + (r - l) / 2)
      var i = l
      var j = r

      while i <= j do
        while ordering.lt(arr(i), pivot) do
          i += 1
        while ordering.lt(pivot, arr(j)) do
          j -= 1
        if i <= j then
          val value = arr(i)
          arr(i) = arr(j)
          arr(j) = value
          i += 1
          j -= 1

      if l < j then
        recursiveQuickSort(arr, l, j)
      if i < r then
        recursiveQuickSort(arr, i, r)
  
  private def quickSort[T: TotalOrdering](arr: Array[T]): Array[T] =
    val len = arr.size
    val result = new Array[T](len)
    var i = 0
    while i < len do
      result(i) = arr(i)
      i += 1
    recursiveQuickSort(result, 0, len - 1)
    result

  private def benchmark[T](values: Array[T], cmp: TotalOrdering[T], minValue: T): Unit =
    val sorted = quickSort(values)(using cmp)

    var last = minValue
    var i = 0
    while i < N do
      val current = sorted(i)
      if cmp.lt(current, last) then
        println(s"Wrong order")
        return
      last = current
      i += 1

  @main def runQuickSortMono(): Unit =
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

  @main def runQuickSortMega(): Unit =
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