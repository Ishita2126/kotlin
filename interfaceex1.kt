interface Machine {
    val info: String

    fun switchOn()

    fun switchOff() {
        println("Machine is off")
    }
}

class Fan : Machine {
    override val info: String = "This is a fan"

    override fun switchOn() {
        println("Fan is on")
    }
}

fun main() {
    val fan = Fan()
    println(fan.info)
    fan.switchOn()
    fan.switchOff()
}
