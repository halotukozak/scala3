import language.experimental.captureChecking

case class Q(respond: Host -> Unit)

val q = Q(x => ())

def f(e: Q, h: Host): Unit = e match
  case Q(respond) => respond(h)
