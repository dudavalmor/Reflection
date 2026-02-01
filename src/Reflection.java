import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Reflection {

    public static void main(String[] args) throws Exception {

        Lista holder = new Lista();

        Field fieldLista = Lista.class.getDeclaredField("lista");
        fieldLista.setAccessible(true);

        Class<?> arrayListClass = Class.forName("java.util.ArrayList");
        Object listaInstanciada = arrayListClass.getDeclaredConstructor().newInstance();
        fieldLista.set(holder, listaInstanciada);

        Object lista = fieldLista.get(holder);
        Method addMethod = lista.getClass().getMethod("add", Object.class);

        addMethod.invoke(lista, "Primeiro");
        addMethod.invoke(lista, 40);
        addMethod.invoke(lista, true);

        Method iterarMethod = lista.getClass().getMethod("iterator");
        Object iterator = iterarMethod.invoke(lista);

        Method hasNextMethod = iterator.getClass().getMethod("hasNext");
        Method nextMethod = iterator.getClass().getMethod("next");

        System.out.println("Valores da lista: ");
        while ((boolean) hasNextMethod.invoke(iterator)){
            Object item = nextMethod.invoke(iterator);
            System.out.println("item");
        }


    }
}
