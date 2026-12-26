import language.experimental.captureChecking

trait Cap extends caps.SharedCapability:
  def name: String

trait A[T]:
  def f()(x: T): String
  def g()(using T): String
  def h[U]()(u: U)(x: T): String

class B extends A[Cap]:
  def f()(x: Cap): String = "f " + x.name
  def g()(using x: Cap): String = "g " + x.name
  def h[U]()(u: U)(x: Cap): String = s"h $u ${x.name}"
