package com.dsburger.reversation;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CircularList<T> {
  private LinkedList<T> list;
  private int maxSize;

  public CircularList(int maxSize) {
    this.list = new LinkedList<>();
    this.maxSize = maxSize;
  }

  public void add(T item) {
    if (list.size() >= maxSize) {
      throw new IllegalStateException("Lista cheia!");
    }
    list.addLast(item);
  }

  public T remove() {
    return list.isEmpty() ? null : list.removeFirst();
  }

  public List<T> getAll() {
    return new ArrayList<>(list);
  }
}