package cask.router

case class EndpointMetadata[T](decorators: Seq[Decorator[?, ?, ?, ?]],
                               endpoint: Endpoint[?, ?, ?, ?],
                               entryPoint: EntryPoint[T, ?])
object EndpointMetadata{
  // `seqify` is used to statically check that the decorators applied to each
  // individual endpoint method line up, and each decorator's `OuterReturned`
  // correctly matches the enclosing decorator's `InnerReturned`. We don't bother
  // checking decorators defined as part of cask.Main or cask.Routes, since those
  // are both more dynamic (and hard to check) and also less often used and thus
  // less error prone
  def seqify1(d: Decorator[?, ?, ?, ?]) = Seq(d)
  def seqify2[T1]
             (d1: Decorator[T1, ?, ?, ?])
             (d2: Decorator[?, T1, ?, ?]) = Seq(d1, d2)
  def seqify3[T1, T2]
             (d1: Decorator[T1, ?, ?, ?])
             (d2: Decorator[T2, T1, ?, ?])
             (d3: Decorator[?, T2, ?, ?]) = Seq(d1, d2, d3)
  def seqify4[T1, T2, T3]
             (d1: Decorator[T1, ?, ?, ?])
             (d2: Decorator[T2, T1, ?, ?])
             (d3: Decorator[T3, T2, ?, ?])
             (d4: Decorator[?, T3, ?, ?]) = Seq(d1, d2, d3, d4)
  def seqify5[T1, T2, T3, T4]
             (d1: Decorator[T1, ?, ?, ?])
             (d2: Decorator[T2, T1, ?, ?])
             (d3: Decorator[T3, T2, ?, ?])
             (d4: Decorator[T4, T3, ?, ?])
             (d5: Decorator[?, T4, ?, ?]) = Seq(d1, d2, d3, d4, d5)
  def seqify6[T1, T2, T3, T4, T5]
             (d1: Decorator[T1, ?, ?, ?])
             (d2: Decorator[T2, T1, ?, ?])
             (d3: Decorator[T3, T2, ?, ?])
             (d4: Decorator[T4, T3, ?, ?])
             (d5: Decorator[T5, T4, ?, ?])
             (d6: Decorator[?, T5, ?, ?]) = Seq(d1, d2, d3, d4)
}
