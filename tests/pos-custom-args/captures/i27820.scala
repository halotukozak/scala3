import language.experimental.captureChecking
import language.experimental.separationChecking

def f(names: Array[String], values: Array[Any]): Unit =
  val fields = names.lazyZip(values).map((name, value) => s"$name = $value")

def exclusive(names: Array[String]^, values: Array[Any]^): Unit =
  val fields = names.lazyZip(values).map((name, value) => s"$name = $value")
  names(0) = "still writable"
