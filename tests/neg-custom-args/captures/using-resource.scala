import language.experimental.captureChecking
import java.io.*
import scala.util.Using

def leakDirect(path: String) =
  Using.resource(new FileReader(path))(r => r) // error

def leakClosure(path: String) =
  Using.resource(new FileReader(path))(r => () => r.read()) // error

def leakApply(path: String) =
  Using(new FileReader(path))(r => r) // error

def leakSecond(a: String, b: String) =
  Using.resources(new FileReader(a), new FileReader(b))((_, y) => () => y.read()) // error

def leakManaged(path: String) =
  Using.Manager(use => use(new FileReader(path))) // error

def leakManagedClosure(path: String) =
  Using.Manager { use => val r = use(new FileReader(path)); () => r.read() } // error
