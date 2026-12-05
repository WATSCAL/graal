package bcGen.Performance

abstract class BinaryOp[T] {
  def apply(lhs: T, rhs: T): T
}

class IntAddition extends BinaryOp[Int] {
  override def apply(lhs: Int, rhs: Int): Int = lhs + rhs
}

class DoubleAddition extends BinaryOp[Double] {
  override def apply(lhs: Double, rhs: Double): Double = lhs + rhs
}

class LongAddition extends BinaryOp[Long] {
  override def apply(lhs: Long, rhs: Long): Long = lhs + rhs
}

class IntXor extends BinaryOp[Int] {
  override def apply(lhs: Int, rhs: Int): Int = lhs ^ rhs
}

class ShortXor extends BinaryOp[Short] {
  override def apply(lhs: Short, rhs: Short): Short = (lhs ^ rhs).toShort
}

class LongXor extends BinaryOp[Long] {
  override def apply(lhs: Long, rhs: Long): Long = lhs ^ rhs
}