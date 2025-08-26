import Reflection.D;
import java.util.ArrayList;
import java.util.List;

/**
interface A extends U {}
interface B {}
interface U {}
class C implements A {}
class D extends C implements B {}
 */

/*
Получить все интерфейсы класса, включая интерфейсы от классов-родителей.
И интерфейсы от родительских интерфейсов.
 */
public class Reflection {
    public static void main(String[] args) {
        List<Class<?>> result = getAllInterfaces(D.class);
        result.forEach(res -> System.out.println(res.getName()));
    }

    private static List<Class<?>> getAllInterfaces(Class<?> cls) {
        List<Class<?>> interfaces = new ArrayList<>();
        // Коллекция интерфейсов из самого класса
        addInterfaces(cls, interfaces);
        // Коллекция интерфейсов из суперкласса
        while (cls != Object.class) {
            assert cls != null;
            cls = cls.getSuperclass();
            if (cls != null) {
                addInterfaces(cls, interfaces);
            }
        }
        return interfaces;
    }

    private static void addInterfaces(Class<?> cls, List<Class<?>> interfaces) {
        // Добавление интерфейса текущего класса
        Class<?>[] currentInterfaces = cls.getInterfaces();
        for (Class<?> iface : currentInterfaces) {
            if (!interfaces.contains(iface)) {
                interfaces.add(iface);
                // Рекурсивное добавление интерфейса из этого интерфейса
                addInterfaces(iface, interfaces);
            }
        }
    }
}
