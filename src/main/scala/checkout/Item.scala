package checkout

enum Item(val price: BigDecimal):
  case Apple extends Item(BigDecimal("0.60"))
  case Orange extends Item(BigDecimal("0.25"))