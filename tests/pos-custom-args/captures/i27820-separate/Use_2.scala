import language.experimental.captureChecking
import language.experimental.separationChecking

def f(names: Array[String]): Unit =
  zip(names).build[Array[String]]
