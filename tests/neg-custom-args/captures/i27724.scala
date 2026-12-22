import language.experimental.captureChecking

class File extends caps.SharedCapability

type Elem[X] = X match
  case List[t] => t

def keepsCaptures(c: File, x: Elem[List[File^{c}]]): Unit =
  val ok: File^{c} = x
  val bad: File^{} = x // error
