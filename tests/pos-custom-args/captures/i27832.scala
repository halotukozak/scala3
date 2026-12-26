import language.experimental.captureChecking

class C extends caps.SharedCapability:
  def use(): Unit = ()

class Box:
  type T = Int
  def get: T = 1

def mk(h: C): C = h

transparent inline def tid[T](x: T): x.type = x
transparent inline def unbox(b: Box): b.T = b.get

def keepsPath(h: C): () ->{h} Unit =
  val c = tid(h)
  () => c.use()

def usesFresh(h: C): Unit =
  val c = tid(mk(h))
  c.use()

def pureArgument(): () -> Int =
  val b = tid(Box())
  val n = unbox(Box())
  () => b.get + n
