package function
import function.TransactionModel
import function.transactionList


fun convertBankCodeToBankName(bankCdoe: String): String {
    return when(bankCdoe) {
        "01" -> "ABA"
        "02" -> "Acleda"
        "03" -> "Wing"
        "04" -> "KB Prasac"
        "05" -> "Chip Mong"
        "06" -> "Woori"
        "07" -> "Armret"
        else -> "Bank Code Not Found!"
    }
}

fun main() {
    val a  = "A"
    println(a.hashCode())
}