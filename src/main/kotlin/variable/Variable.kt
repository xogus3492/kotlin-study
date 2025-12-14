package variable

class Variable {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val name: String = "장태현"
            val address = "인천"
            var age = 20
            //address = "서울"
            age = 24

            println("이름 : $name")
            println("주소 : $address")
            println("age : $age")
        }
    }
}