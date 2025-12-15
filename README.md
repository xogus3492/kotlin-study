## 코틀린 사용 이유

- 안정성 + 유지보수 + 개발 속도 향상
- 성능 향상 목적 X (단, Coroutine + WebFlux에서는 실질적인 서버 스케일링 이점 존재)

## 장점

1. Java와의 상호 운용성

   1-1. Java와 Kotlin은 완전히 상호 운용 가능함

   1-2. Java <-> Kotlin 간 코드 호출 가능

   1-3. Java  <-> Kotlin 간 라이브러리 사용가능

2. 간결성

   2-1. Kotlin은 Java보다 비교적 코드가 간결하여 가독성이 좋음

   2-2. ex)

    ```java
    public class User {
        private final String name;
    
        public User(String name) {
            this.name = name;
        }
    
        public String getName() {
            return name;
        }
    }
    ```

    ```kotlin
    data class User(val name: String)
    ```

   ⇒ 보일러 플레이트 제거

3. Null Safety(안전)

   3-1. Kotlin의 Null Safety(안전) 기능은 Java의 일반적인 예외인 NullPointerExceptrion을 방지함

   3-2. IntelliJ에서는 null이 String none-null 타입의 값이 될 수 없다는 컴파일 에러를 발생시킴

   ![img1.png](img1.png)

   3-3. 타입 뒤에 ?를 붙이면 nullable한 type으로 변환

   ![img2.png](img2.png)

4. 타입 추론

   4-1. 변수나 함수를 선언하거나 연산이 이루어질 때 자료형을 코드에 명시하지 않아도 코틀린이 자동으로 자료형을 추론하는 기능

    ```kotlin
    // 변수 타입 추론
    val str = "문자열" // String
    val num1 = 10 // Int
    val num2 = 100L // Long
    
    // 함수 반환타입 추론
    // 기본형태
    fun fun1(a:Int, b:Int): Int {
    	return a + b
    }
    // 타입추론 변형 (단일 표현식 함수)
    fun fun1(a:Int, b:Int) = a + b // Int
    ```

   ⇒ 코드가 더 간결해짐


## 단점

1. Java보다 컴파일 타임이 비교적 느림

   1. Kotlin 컴파일 과정
   
      1. Kotlin 컴파일러가 Kotlin 코드를 컴파일하여 바이트코드(.class)를 생성함. 이 때 Kotlin 코드가 참조하는 Java 코드도 함께 로딩되어 사용됨.

      2. Java 컴파일러가 Java 코드를 컴파일하여 바이트 코드(.class)를 생성함. 이 때 이미 컴파일된 코틀린의 바이트코드(.class)의 경로를 class path에 추가해 컴파일함.
      ⇒ class path : “Java 컴파일러가 참고할 (.class)들의 위치 목록”