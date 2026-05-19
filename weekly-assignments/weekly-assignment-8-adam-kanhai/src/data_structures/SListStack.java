package data_structures;

import data_structures.interfaces.SList;
import data_structures.interfaces.SStack;

public class SListStack<E> implements SStack<E>{
    private SList<E> stack;

    public SListStack(SList<E> list) {
        stack = list;
    }

    public void push(E e) {
        stack.add(0, e);
    }

    public E peek() {
        return stack.get(0);
    }

    public E pop() {
        return stack.remove(0);
    }

    public String toString() {
		return stack.toString();
	}
}
