import language.experimental.captureChecking

trait Build[-From, +To]

object Build:
  given fromArray: [A] => Build[Array[?], Array[A]] = new Build[Array[?], Array[A]] {}

final class Zip[C](source: C):
  def build[To](using Build[C, To]): Unit = ()

def zip[A](xs: Array[A]): Zip[Array[A]] = Zip(xs)
