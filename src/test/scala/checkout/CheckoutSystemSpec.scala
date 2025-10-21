package checkout

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class CheckoutSystemSpec extends AnyFlatSpec with Matchers:
  import Item._
  import CheckoutSystem._

  "CheckoutSystem" should "calculate total for single apple" in {
    calculateTotal(List(Apple)) shouldBe BigDecimal("0.60")
  }

  it should "calculate total for single orange" in {
    calculateTotal(List(Orange)) shouldBe BigDecimal("0.25")
  }

  it should "calculate total for multiple items" in {
    calculateTotal(List(Apple, Apple, Orange, Apple)) shouldBe BigDecimal("2.05")
  }

  it should "return zero for empty basket" in {
    calculateTotal(List()) shouldBe BigDecimal("0.00")
  }

  it should "calculate total for multiple oranges" in {
    calculateTotal(List(Orange, Orange, Orange)) shouldBe BigDecimal("0.75")
  }