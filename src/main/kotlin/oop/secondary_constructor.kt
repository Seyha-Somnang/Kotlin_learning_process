package oop

class Transfer(val transactionAmount: Double) {
    constructor(fee: Double, transferAmount: Double): this(transferAmount + fee) {}

    init {
        if(transactionAmount <= 0.0) println("You can do a transaction with 0 Dollar.")
        else println("Your transfer money is successfull")
    }
}

fun main() {
    val fee: Double = 10.0
    val transferAmount: Double = 1000.0

    val transfer1 = Transfer(fee = fee, transferAmount = transferAmount)
}