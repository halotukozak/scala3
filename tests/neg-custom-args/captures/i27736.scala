import language.experimental.captureChecking

transparent inline def first(a: Option[AnyRef^]): Any = a.get

def test(c: AnyRef^): () -> Unit =
  val x = first(Option(c))
  () => println(x) // error
