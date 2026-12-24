import scala.util.Using
class Mine
object MineR extends Using.Releasable[Mine]:
  def release(m: Mine): Unit = ()
def mine = Using.resource(Mine())(_ => 1)(using MineR)
def plain(p: String) = Using.resource(new java.io.FileReader(p))(_.read())
def two(p: String) = Using.resources(Mine(), new java.io.FileReader(p))((_, r) => r.read())(using MineR, summon)
def gen[R: Using.Releasable](r: R) = Using.resource(r)(x => x)
def singleton = Using.Manager { use =>
  val x = new java.io.FileReader("a")
  val y: x.type = use(x)
  y.read()
}
def implicitly_ = Using.Manager { implicit use => summon[Using.Manager].acquire(new Mine)(using MineR) }
