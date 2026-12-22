inline def f[A](a: A, inline op: A => Any) = op((a: A | Null).nn)

def inlined = f("".trim, _.trim)

def direct =
  val s = "".trim
  val t: s.type | Null = s
  t.nn.length
