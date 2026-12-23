# Generics (обобщения)

## Цель занятия

Понять, зачем в Java нужны generics, и научиться использовать обобщённые коллекции и простые generic-методы, чтобы писать более безопасный и понятный код.

## Что сегодня изучаем?

- Проблема «сырого» типа и ошибок во время выполнения.
- Что такое параметр типа (`<T>`).
- Generic-коллекции: `ArrayList<String>`, `Map<String, Integer>`.
- Обобщённые методы.
- Ограничения generics: только ссылочные типы, нельзя `new T()` в простом виде.
- Как читать сообщения компилятора о типах.

## Основная терминология

| Термин | Определение |
| ------ | ----------- |
| Generics (обобщения) | Механизм Java, позволяющий указать тип данных как параметр |
| Параметр типа | Имя типа в угловых скобках, например `T`, `E`, `K`, `V` |
| Типобезопасность | Свойство кода, при котором несовместимые типы обнаруживаются на этапе компиляции |
| Сырой тип (raw type) | Коллекция без параметра типа, например `ArrayList` вместо `ArrayList<String>` |
| Обобщённый метод | Метод, который объявляет собственный параметр типа |
| Автоупаковка | Автоматическое преобразование примитива в объект-обёртку, например `int` в `Integer` |

## Теория

До generics коллекции могли хранить любые объекты. Это удобно на первый взгляд, но опасно: в один список можно случайно положить строку, число и объект другого класса. Ошибка проявится не сразу, а позже — при чтении и приведении типа.

Generics позволяют указать, какие именно данные хранит коллекция. Запись `ArrayList<String>` означает: «этот список хранит только строки». Если попытаться добавить число, программа не скомпилируется. Так ошибка обнаруживается раньше, а код становится понятнее.

Параметр типа записывается в угловых скобках. Часто используют `T` (type), `E` (element), `K` (key), `V` (value). В учебных примерах достаточно понимать запись `Box<T>` как «коробка для значения типа T».

Generics работают со ссылочными типами. Поэтому вместо `int`, `double`, `boolean` используются классы-обёртки: `Integer`, `Double`, `Boolean`. Java умеет автоматически упаковывать и распаковывать такие значения.

На базовом уровне generics чаще всего встречаются в коллекциях. Этого уже достаточно, чтобы писать аккуратный код: списки заказов, карты пользователей, наборы уникальных значений. Писать собственные generic-классы полезно, когда нужно понять принцип, но в реальных учебных задачах важнее уверенно использовать generic-коллекции.

## Базовый синтаксис

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Анна");
        names.add("Илья");

        String first = names.get(0);
        System.out.println(first);
    }
}
```

- `ArrayList<String>` — список, который хранит только строки.
- `<>` справа можно оставить пустыми: тип выводится из объявления.
- `names.get(0)` сразу возвращает `String`, ручное приведение типа не нужно.

## Практические примеры

### Пример 1. Типобезопасный список товаров

```java
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> products = new ArrayList<>();
        products.add("Хлеб");
        products.add("Молоко");
        // products.add(100); // Ошибка компиляции: ожидается String

        for (String product : products) {
            System.out.println("Товар: " + product);
        }
    }
}
```

Компилятор не даёт положить в список лишний тип.

### Пример 2. Generic-метод для печати массива

```java
public class Main {
    public static <T> void printArray(T[] items) {
        for (T item : items) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        String[] names = {"Анна", "Илья", "Мария"};
        Integer[] scores = {90, 75, 88};

        printArray(names);
        System.out.println("---");
        printArray(scores);
    }
}
```

Один метод работает с массивами разных типов.

### Пример 3. Простой generic-класс

```java
class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

public class Main {
    public static void main(String[] args) {
        Box<String> message = new Box<>("Заказ готов");
        Box<Integer> count = new Box<>(3);

        System.out.println(message.getValue());
        System.out.println("Количество: " + count.getValue());
    }
}
```

Класс `Box<T>` хранит значение любого выбранного типа, но тип фиксируется при создании объекта.

## Разбор примера

В примере с `Box<T>` буква `T` — параметр типа. Когда мы пишем `Box<String>`, вместо `T` подставляется `String`. Поэтому метод `getValue()` возвращает строку, а `setValue()` принимает только строку.

Если создать `Box<Integer>`, тот же класс будет работать с целыми числами. При этом писать два разных класса `StringBox` и `IntegerBox` не нужно. Это и есть главная идея generics: один алгоритм или контейнер — разные типы данных.

Типичная ошибка начинающих — использовать raw type: `ArrayList list = new ArrayList();`. Такой код компилируется, но теряет преимущества проверки типов. Всегда указывайте параметр типа.

## Итоги занятия

- Generics позволяют указать, с каким типом данных работает класс, метод или коллекция.
- Generic-коллекции защищают от случайного добавления неверного типа.
- Параметры типов работают со ссылочными типами; для примитивов используют обёртки.
- Чаще всего на практике достаточно уверенно использовать `ArrayList<T>`, `HashSet<T>`, `HashMap<K, V>`.

## Вопросы для самопроверки

- Какую проблему решают generics?
- Чем `ArrayList<String>` отличается от `ArrayList` без параметра типа?
- Почему нельзя написать `ArrayList<int>`?
- Что означает параметр `T` в записи `Box<T>`?
- Когда ошибка с неверным типом обнаруживается: при компиляции или при запуске?

## Дополнительные материалы

- [Oracle Java Tutorials: Generics](https://docs.oracle.com/javase/tutorial/java/generics/index.html)
- [Oracle Java Tutorials: Generic Types](https://docs.oracle.com/javase/tutorial/java/generics/types.html)
- [Java API: java.util.ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)
