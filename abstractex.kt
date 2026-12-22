abstract class Animal {
    abstract fun sound()

    fun eat() {
        println("Animal is eating")
    }
}

class Dog : Animal() {
    override fun sound() {
        println("Dog says Woof")
    }
}

fun main() {
    val dog = Dog()
    dog.eat()
    dog.sound()
}
