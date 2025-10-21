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
    calculateTotal(List(Apple, Apple, Orange, Apple)) shouldBe BigDecimal("1.45")
  }

  it should "return zero for empty basket" in {
    calculateTotal(List()) shouldBe BigDecimal("0.00")
  }

  it should "apply buy one get one free on apples" in {
    calculateTotal(List(Apple, Apple)) shouldBe BigDecimal("0.60")
    calculateTotal(List(Apple, Apple, Apple)) shouldBe BigDecimal("1.20")
    calculateTotal(List(Apple, Apple, Apple, Apple)) shouldBe BigDecimal("1.20")
  }

  it should "apply 3 for 2 offer on oranges" in {
    calculateTotal(List(Orange, Orange, Orange)) shouldBe BigDecimal("0.50")
    calculateTotal(List(Orange, Orange, Orange, Orange)) shouldBe BigDecimal("0.75")
    calculateTotal(List(Orange, Orange, Orange, Orange, Orange, Orange)) shouldBe BigDecimal("1.00")
  }

  it should "apply both offers together" in {
    calculateTotal(List(Apple, Apple, Orange, Orange, Orange)) shouldBe BigDecimal("1.10")
  }