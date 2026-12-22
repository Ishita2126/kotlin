open class Vehicle(var brand: String) {
    fun details() {
        println("Brand is $brand")
    }
}

class Car(var model: String) : Vehicle(model) {
    fun drive() {
        println("Driving $model")
    }
}

fun main() {
    val car = Car("Honda")
    car.drive()
    car.details()
}
