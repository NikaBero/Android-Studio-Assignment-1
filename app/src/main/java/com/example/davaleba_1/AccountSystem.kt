package com.example.davaleba_1

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Success: Deposited $$amount to $ownerName's account.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Success: Withdrew $$amount from $ownerName's account.")
        } else {
            println("Error: Insufficient funds for $ownerName.")
        }
    }

    fun printInfo() {
        println("--- Account Details ---")
        println("Owner: $ownerName | Account: $accountNumber")
        println("Current Balance: $${getBalance()}")
        println("-----------------------")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Limit Exceeded: Cannot withdraw more than $500 from Savings ($ownerName).")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    private val transactionFee: Double = 2.0

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("Error: Insufficient funds to cover amount + fee for $ownerName.")
        }
    }
}

fun main() {
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    println(">>> TESTING SAVINGS ACCOUNT")
    savings.deposit(1000.0)
    savings.withdraw(300.0)
    savings.withdraw(600.0)
    savings.printInfo()

    println("\n>>> TESTING VIP ACCOUNT")
    vip.deposit(1000.0)
    vip.withdraw(50.0)
    vip.printInfo()

    println("\n>>> TESTING POLYMORPHISM (BONUS)")
    val accounts: List<Account> = listOf(savings, vip)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}