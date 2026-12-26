import language.experimental.captureChecking

trait Fs extends caps.SharedCapability
class Host(val fs: Fs) extends caps.SharedCapability
