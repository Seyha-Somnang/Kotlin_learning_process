package learning

//fun main() {
//    val phoneDevices: Array<String> = arrayOf("Iphone", "Samsung", "Nokia", "Pixel", "Sony", "Oppo", "Vivo", "Xiaomi")
//
//    for (device in phoneDevices.indices) {
//        println("$device phone brand is : ${phoneDevices[device]}")
//    }
//}

fun main() {
    val username: String = "seyha"
    val password: Int = 12345
    var usernameInput: String;
    var passwordInput: Int;
    var errorCount = 0

    do {
        print("Username : ")
        usernameInput = readln()
        print("Password : ")
        passwordInput = readln().toInt()
        if(usernameInput != username || passwordInput != password) {
            errorCount++
            println("Invaild Username or Password.")
        } else println("Login Successfully.")
    } while ((usernameInput != username || passwordInput != password) && errorCount < 3)

    println("Hello Sir")
}