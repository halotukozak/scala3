import language.experimental.captureChecking

type Loop[Tup <: Tuple, T] <: Boolean = Tup match
  case EmptyTuple => true
  case T *: tail => Loop[tail, T]
  case _ => false

type IsElem[X, T] <: Boolean = X match
  case List[T] => true
  case _ => false

trait Ev[Tup <: Tuple, T]
given [Tup <: Tuple, T] => (Loop[Tup, T] =:= true) => Ev[Tup, T] = new Ev[Tup, T] {}

class Fruit

def f[T](using IsElem[List[Fruit], T] =:= true): Unit = ()

def test =
  summon[Ev[(Fruit, Fruit), Fruit]]
  f[Fruit]
