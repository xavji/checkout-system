package checkout

object CheckoutSystem:
  def calculateTotal(items: List[Item]): BigDecimal =
    val appleCount = items.count(_ == Item.Apple)
    val orangeCount = items.count(_ == Item.Orange)

    // Buy one get one free on apples: pay for half (rounded up)
    val applesCost = ((appleCount + 1) / 2) * Item.Apple.price

    // 3 for 2 on oranges: every 3 oranges, pay for 2
    val orangesCost = (orangeCount - orangeCount / 3) * Item.Orange.price

    applesCost + orangesCost