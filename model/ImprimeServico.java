package model;

import java.util.ArrayList;
import java.util.List;

public class ImprimeServico<T> {
    private List<T> list = new ArrayList<>();

    public ImprimeServico() {
    }

    public void adicionar(T valor) {
        list.add(valor);
    }

    public T primeiro() {
        if (list.isEmpty()) {
            throw new IllegalStateException("a lista está vazia");
        }
        return list.get(0);
    }

    public void imprimir() {
        System.out.println("[");
        if (!list.isEmpty()) {
            System.out.println(list.get(0));
        }
        for (int i = 1; i < list.size(); i++) {
            System.out.println(", " + list.get(i));
        }
        System.out.println("]");
    }

}
