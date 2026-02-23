package learning

import com.sun.tools.jconsole.JConsolePlugin
import javax.print.attribute.standard.RequestingUserName

typealias name = String
typealias age = Byte
typealias pob = String
typealias success = () -> Unit

fun main() {
    val username: name = "Seyha"
    val age: age = 12
    val placeOfBirth: pob = "Siem Reap"
}

fun wasBorn (
    userName: name,
    aga: age,
    placeOfBirth: pob,
    isBorn: success
) {

}