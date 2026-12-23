import scala.reflect.ClassTag

class File

transparent inline def viaVal(y: File^) =
  val z = y
  z

transparent inline def viaLambda(y: File^) =
  val f = (z: File^{y}) => z
  f(y)

transparent inline def fill[T: ClassTag](x: T): Array[T] =
  val array = new Array[T](1)
  array(0) = x
  array
