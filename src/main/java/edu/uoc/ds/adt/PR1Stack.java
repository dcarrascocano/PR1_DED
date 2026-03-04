package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Stack;
import edu.uoc.ds.adt.sequential.StackArrayImpl;
import edu.uoc.ds.adt.util.Point;

public class PR1Stack {

    private Stack<Point> stack;

    public PR1Stack(int capacity) {
        this.stack = new StackArrayImpl<>(capacity);
    }

    public Stack<Point> getStack() {
        return this.stack;
    }

    public void push(Point p) {
        this.stack.push(p);
    }

    public Point pop() {
        return this.stack.pop();
    }
}