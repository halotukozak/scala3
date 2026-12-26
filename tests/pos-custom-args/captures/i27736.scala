import language.experimental.captureChecking

transparent inline def f(a: Any): Unit = ()
transparent inline def byName(a: => Any): Unit = ()
def id[T](x: T): T = x

def test(c: AnyRef^): Unit =
  f(Option(c))
  f(List(c))
  f(c :: Nil)
  f(id(c))
  byName(Option(c))
