# 00_변수와 데이터 타입

## 변수의 선언

1. val : 변수 선언 시, 값을 변경하지 않을 때 (= final)
2. var : 변수 선언 시 값을 변경할 수 있을 때

```kotlin
// ex)
val variableName : String = "값1"
// 1. val           
//     => 변수 선언 키워드
// 2. variableName  
//     => 변수명
// 3. String        
//     => 데이터 타입 
//     => 생략 가능, optional
//     => 생략 시, 변수 값을 가지고 "타입 추론"
// 4. "값1"          
//     => 변수 값 
```

## 데이터 타입

1. 코틀린은 Reference Data Type (객체(메모리)를 생성/할당하는 방식) 을 사용.

   ⇒ “int”와 같은 기본형을 “Int”와 같이 참조형으로 선언하여 씀. 단, 참조형으로 생성된 객체는 컴파일 과정에서 기본형으로 대체됨

2. 최상위 클래스 “Any” (= Object)
3. 종류

   3-1. 정수형

    - Long(64bits)
    - Int(32) → default
    - Short(16)
    - Byte(8)

   3-2. 실수형

    - Double(64Bits) → default
    - Float(32)

   3-3. 논리형

    - Boolean (true/false)

   3-4. 문자형

    - Char(16Bits)

   3-5. 문자열

    - String