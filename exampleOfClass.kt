open class Calculator {
    fun multiply() {
        val result = 12 * 5
        println("Result is $result")
    }
}

class AdvancedCalculator : Calculator() {
    fun calculate() {
        super.multiply()
        println("Multiplication completed")
    }
}

fun main() {
    val calc = AdvancedCalculator()
    calc.calculate()
}
