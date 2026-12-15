package oop

class BankAccount(
    val accountID: String,
    var balance: Double
) {
    constructor() : this("", 0.0)

    init {
        println("Account $accountID created with balance: ${balance.toInt()}")
    }

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${amount.toInt()} -> New balance: ${balance.toInt()}")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdrew ${amount.toInt()} -> New balance: ${balance.toInt()}")
        } else {
            println("Error: Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}

fun main() {
    val account = BankAccount(accountID = "ACC-101", balance = 1000.0)
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)
}
