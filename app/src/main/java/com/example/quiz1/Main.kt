package com.example.quiz1

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0
    fun getBalance(): Double {
        return balance
    }
    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit successful. Amount: $$amount. New balance: $$balance")
        } else {
            println("Deposit failed. Amount must be positive.")
        }
    }
    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal successful. Amount: $$amount. New balance: $$balance")
        } else {
            println("Withdrawal failed for account $accountNumber. Current balance: $$balance")
        }
    }
    fun printInfo() {
        println("\n--- Account Information ---")
        println("Account Type: ${this::class.simpleName}")
        println("Account Number: $accountNumber")
        println("Owner Name: $ownerName")
        println("Current Balance: $${"%.2f".format(balance)}")
        println("---------------------------\n")
    }
}
class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {

    private val WITHDRAWAL_LIMIT = 500.0
    override fun withdraw(amount: Double) {
        if (amount > WITHDRAWAL_LIMIT) {
            println("Withdrawal failed for Savings Account $accountNumber. Transaction limit exceeded: Max withdrawal is $$WITHDRAWAL_LIMIT.")
        } else {
            super.withdraw(amount)
        }
    }
}
class VIPAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    val transactionFee: Double = 2.0
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (amount > 0 && getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("Note: A transaction fee of $$transactionFee was applied.")
        } else {
            println("Withdrawal failed for VIP Account $accountNumber. Total required (Amount + Fee): $$totalAmount. Current balance: $${"%.2f".format(getBalance())}")
        }
    }
}
fun main() {
    println("--- Assignment 1: Kotlin Account System Test ---\n")

    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    println("--- Initial State ---")
    savings.printInfo()
    vip.printInfo()

    println("\n--- Deposit Test (1000.0) ---")
    savings.deposit(1000.0)
    vip.deposit(1000.0)

    println("\n--- Savings Account Withdrawal Test (Limit \$500) ---")
    println("\n-> Attempting withdrawal of \$400 (Should Succeed)")
    savings.withdraw(400.0)

    println("\n-> Attempting withdrawal of \$600 (Should Fail due to limit)")
    savings.withdraw(600.0)

    println("\n--- VIP Account Withdrawal Test (Fee \$2.0) ---")
    println("\n-> Attempting withdrawal of \$50.0 (Total cost \$52.0)")
    vip.withdraw(50.0)

    println("\n-> Attempting withdrawal of \$950.0 (Total cost \$952.0 - Should Fail)")
    vip.withdraw(950.0)

    println("\n--- Final State ---")
    savings.printInfo()
    vip.printInfo()
}