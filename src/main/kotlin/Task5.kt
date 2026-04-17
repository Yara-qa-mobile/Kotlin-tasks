fun main() {
    val car = Car("Toyota", 180, "Бензин", 4)
    val ev = ElectricCar("Tesla", 250, 4)

    car.describe()
    println()
    ev.describe()
}

open class Vehicle(val brand: String, val speed: Int, val fuelType: String?) {
    open fun describe() {
        print("$brand, $speed км/год, паливо: $fuelType")
    }
}

open class Car(brand: String, speed: Int, fuelType: String?, val nDoors: Int) :
    Vehicle(brand, speed, fuelType) {
    override fun describe() {
        super.describe()
        print(", дверей: $nDoors")
    }
}

class ElectricCar(brand: String, speed: Int, nDoors: Int) :
    Car(brand, speed, fuelType = null, nDoors) {
    override fun describe() {
        println("$brand, $speed км/год, електро, дверей: $nDoors")
    }
}