package bcGen.Performance

abstract class TotalOrdering[T] {
  def lt(lhs: T, rhs: T): Boolean
  def equiv(lhs: T, rhs: T): Boolean
}

class IntOrdering extends TotalOrdering[Int] {
  override def lt(lhs: Int, rhs: Int): Boolean = lhs < rhs
  override def equiv(lhs: Int, rhs: Int): Boolean = lhs == rhs
}

class DoubleOrdering extends TotalOrdering[Double] {
  override def lt(lhs: Double, rhs: Double): Boolean = lhs < rhs
  override def equiv(lhs: Double, rhs: Double): Boolean = lhs == rhs
}

class LongOrdering extends TotalOrdering[Long] {
  override def lt(lhs: Long, rhs: Long): Boolean = lhs < rhs
  override def equiv(lhs: Long, rhs: Long): Boolean = lhs == rhs
}

class ShortOrdering extends TotalOrdering[Short] {
  override def lt(lhs: Short, rhs: Short): Boolean = lhs < rhs
  override def equiv(lhs: Short, rhs: Short): Boolean = lhs == rhs
}