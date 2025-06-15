package com.dsburger.beverage;

import java.util.*;

public class CircularBeverageQueue {
    private final Beverage[] belt;
    private int start;
    private int end;
    private int size;

    public CircularBeverageQueue(int capacity) {
        if (capacity % 2 != 0 || capacity < 8) {
            throw new IllegalArgumentException("O tapete deve ter tamanho par e mínimo de 8 posições");
        }
        this.belt = new Beverage[capacity];
        this.start = 0;
        this.end = 0;
        this.size = 0;
    }

    public void add(Beverage beverage) {
        if (isFull()) {
            throw new IllegalStateException("Tapete de bebidas cheio");
        }
        belt[end] = beverage;
        end = (end + 1) % belt.length;
        size++;
    }

    public Beverage remove() {
        if (isEmpty()) {
            throw new NoSuchElementException("Tapete de bebidas vazio");
        }
        Beverage beverage = belt[start];
        belt[start] = null;
        start = (start + 1) % belt.length;
        size--;
        return beverage;
    }

    public Beverage peek() {
        if (isEmpty()) return null;
        return belt[start];
    }

    public List<Beverage> getAll() {
        List<Beverage> beverages = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            beverages.add(belt[(start + i) % belt.length]);
        }
        return beverages;
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == belt.length; }
    public int capacity() { return belt.length; }
    public int getStartIndex() { return start; }
    public int getEndIndex() { return end; }
}