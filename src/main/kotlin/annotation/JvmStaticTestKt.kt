package annotation

class JvmStaticTestKt {

    /**
     * companion object
     *
     * 1. object
     *      = 자바와 static과 new 키워드와 대응됨. 클래스 정보 적재와 객체 선언이 동시에 이루어짐.
     *      - 그말인 즉, JVM의 Method area(static 영역), Heap Area(인스턴스 영역)에 동시에 적재됨.
     * 2. object VS compinion object
     *      2-1. object
     *          - 앱 전역에서 하나만 존재해야 할 때
     *          - 상태를 공유해야 할 때
     *          - 유틸성 클래스
     *      2-2. compinion obeject
     *          - 특정 클래스와 밀접한 로직
     *          - static 메서드/상수 대체
     *          - 팩토리 메서드
     */
    companion object {
        /**
         * @JvmStatic
         * 코틀린의 companion object 내의 멤버(함수, 프로퍼티)를 자바에서 진짜 정적(static) 멤버처럼 직접 호출할 수 있게 해주는 역할.
         *
         * 자바와 코틀린 간의 상호운용성을 높여주고 @JvmStatic을 붙이면 컴파일 시점에 자바에서 바로 접근 가능한 정적 메소드가 추가되어,
         * INSTANCE.메서드() 대신 클래스명.메서드() 형태로 호출할 수 있게 됨.
         */
        @JvmStatic
        fun enableJvmStatic() {
        }

        fun disableJvmStatic() {
        }
    }
}