object NamedCap extends Cap:
  def name = "cap"

@main def Test =
  val a: A[Cap] = B()
  println(a.f()(NamedCap))
  println(a.g()(using NamedCap))
  println(a.h()(1)(NamedCap))
