package homework

class BankAccount(
    val accountHolder: String,
    val accountType: String,
    var balance: Double
) {
    init {
        println("Initializing account for $accountHolder...")
        require(balance >= 0) { "Initial balance cannot be negative!" }
        require(accountHolder.isNotBlank()) { "Account holder name cannot be empty." }
    }

    fun onFreeze() {
        println("Account for $accountHolder ($accountType) has been FROZEN. No further transactions allowed.")
    }

    fun onClose() {
        balance = 0.0
        println("Account for $accountHolder closed. Remaining balance cleared.")
    }
}

val savingAcc = BankAccount("Alice Smith", "Saving Account", 1500.0)
val depositAcc = BankAccount("Bob Jones", "Deposit Account", 10000.0)
val loanAcc = BankAccount("Charlie Brown", "Loan Account", 0.0)
val businessAcc = BankAccount("Tech Corp", "Business Account", 50000.0)
val studentAcc = BankAccount("Diana Prince", "Student Account", 250.0)

inline fun executeBankTask(
    taskName: String,
    noinline onLog: (String) -> Unit,
    block: () -> Unit
) {
    val start = System.currentTimeMillis()

    block()

    val end = System.currentTimeMillis()
    val duration = end - start

    onLog("Task '$taskName' completed in ${duration}ms")
}

fun main() {
    executeBankTask(
        taskName = "Annual Interest Calculation",
        onLog = { println("SYSTEM LOG: $it") }
    ) {
        println("Calculating interest for 10,000 accounts...")
        Thread.sleep(120)
    }
}