import language.experimental.captureChecking
import java.io.*
import scala.util.{Try, Using}

def one(path: String): String =
  Using.resource(new BufferedReader(new FileReader(path)))(_.readLine())

def two(a: String, b: String): String =
  Using.resources(new FileReader(a), new FileReader(b))((x, y) => s"${x.read()}${y.read()}")

def four(p: String): Int =
  Using.resources(new FileReader(p), new FileReader(p), new FileReader(p), new FileReader(p)):
    (a, b, c, d) => a.read() + b.read() + c.read() + d.read()

def safeApply(path: String): Try[String] =
  Using(new BufferedReader(new FileReader(path)))(_.readLine())

def manager(path: String): Try[Int] =
  Using.Manager(use => use(new FileReader(path)).read())

class Own extends AutoCloseable:
  def close(): Unit = ()

object OwnReleasable extends Using.Releasable[Own]:
  def release(o: Own^): Unit = o.close()

def custom: Int = Using.resource(Own())(_ => 1)(using OwnReleasable)

def outer(r: FileReader^, other: FileReader^): Int =
  Using.resource(r)(x => x.read() + other.read())

def generic[R: Using.Releasable](r: R): Int =
  Using.resource(r)(_ => 1)

def managerDependent(path: String): Try[Int] =
  Using.Manager { use =>
    val file = use(new FileReader(path))
    val buffered = use(new BufferedReader(file))
    buffered.read()
  }

def managerSingleton(path: String): Try[Int] =
  Using.Manager { use =>
    val x = new FileReader(path)
    val y: x.type^{use} = use(x)
    y.read()
  }

def managerParam(path: String): Try[Int] =
  def open()(using use: Using.Manager): FileReader^{use} = use(new FileReader(path))
  Using.Manager { implicit use => open().read() }
