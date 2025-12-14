package variable

/**
 * 타입 추론
 * 타입을 명시 하지 않았을 경우
 */
class DataType {

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            // 숫자타입
            val num1 = 123 // Int
            val num2 = 123L // Long
            val num3 = -123 // Int
            val num4: Long = 123 // Long
            val num5: Any = 123 // Any
            val num6 = 123.456 // Double
            val num7: Double = 123.456 // Double
            val num8: Float = 123.456F // Float

            // 논리타입
            val isTrue = true // Boolean
            val isFalse: Boolean = false // Boolean
            var isFalse2: Any = false // Any

            // 문자타입 ('', "" 구분)
            val character = 'a' // Char
            println(character)
            println(character + 1)

            // 문자열 타입
            val str1 = "text"
            val str2: Any = "text"

            // Any는 타입 변경 가능
            isFalse2 = "cheange"
        }

    }
}