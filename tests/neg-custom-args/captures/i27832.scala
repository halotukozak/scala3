import language.experimental.captureChecking

class C extends caps.SharedCapability:
  def use(): Unit = ()

class Host(val c: C) extends caps.SharedCapability

given fromHost(using h: Host): C = h.c

def mk(h: C): C = h

inline def id[T](x: T): x.type = x
transparent inline def tid[T](x: T): x.type = x

def viaSummon(using h: Host): () -> Unit =
  val c = summon[C]
  () => c.use() // error

def viaTransparent(h: C): () -> Unit =
  val c = tid(mk(h))
  () => c.use() // error

def viaInline(h: C): () -> Unit =
  val c = id(mk(h))
  () => c.use() // error
