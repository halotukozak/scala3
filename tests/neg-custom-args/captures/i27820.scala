import language.experimental.captureChecking
import language.experimental.separationChecking

class Ref extends caps.Mutable
class Sh extends caps.SharedCapability
class F[-A]
class Inv[A]

def shared(s: Sh^): F[Sh^{s}] =
  F[Sh^{caps.any.rd}]() // error

def invariant(r: Ref): Inv[Ref^{r.rd}] =
  val x: Inv[Ref^{caps.any.rd}] = Inv()
  x // error
