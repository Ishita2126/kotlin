fun main() {
    try {
        val marks: Int = 500
        val subjects: Int = 0
        val average: Int = marks / subjects
        println(average)
    } catch (e: ArithmeticException) {
        println("Error: ${e.message}")
    }
}
