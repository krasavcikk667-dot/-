Лекция 3: наследование, композиция и агрегация

Салыстыру кестесі

Тақырып | Қатынас | Өмірлік циклі | Мысал
Наследование | Student is-a Person | Student Person-ның қасиеттері мен әдістерін алады | Student extends Person
Композиция | Engine part-of Car | Car Engine-ді өзі жасайды және оған иелік етеді | final Engine engine = new Engine()
Агрегация | Car has-a Driver | Driver бөлек жасалып, Car-ға беріледі; өзі жеке өмір сүре алады | new Car(driver)

Қысқаша: наследование — класс пен класс қатынасы. Композиция және агрегация — объектілер қатынасы. Композицияда Car өз Engine-іне иелік етеді; агрегацияда Driver Car-дан бөлек жасалады.

Код: _/src/Lecture3Demo.java

Іске қосу (репозиторийдің түбірінен)
javac _\src\Lecture3Demo.java
java -cp _\src Lecture3Demo

Күтілетін нәтиже
Student eats differently
Student learns
Engine started
Driver: Aida
Driver: Aida
