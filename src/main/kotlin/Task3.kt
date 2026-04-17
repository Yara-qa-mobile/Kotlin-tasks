fun main() {
    val acc = BankAccount("Іван", 1000.0)

    println(acc.deposit(500.0))
    println(acc.withdraw(200.0))
    println(acc.withdraw(9999.0))
}

class BankAccount(
    val owner: String,
    var balance: Double = 0.0
) {
    private fun validate(money: Double): Boolean =
        when {
            money < 0 -> false
            else -> true
        }

    fun deposit(money: Double): String {
        if (!validate(money)) return "Невалідне значення"
        balance += money
        return "Баланс: $balance"
    }

    fun withdraw(money: Double): String {
        if (!validate(money)) return "Невалідне значення"
        if (balance < money) return "Помилка: недостатньо коштів"
        balance -= money
        return "Баланс: $balance"
    }

    internal fun getStatement(): String {
        return "BankAccount{owner=$owner, balance=$balance}"
    }

}