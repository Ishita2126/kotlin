open class Shape {
    open fun area(a: Int, b: Int) {
        println("Rectangle area is ${a * b}")
    }
}

class Triangle : Shape() {
    override fun area(a: Int, b: Int) {
        println("Triangle area is ${a * b / 2}")
    }
}

fun main() {
    val shape: Shape = Triangle()
    shape.area(10, 8)
}
