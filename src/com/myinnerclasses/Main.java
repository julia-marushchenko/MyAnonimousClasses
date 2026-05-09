package com.myinnerclasses;

/**
 * Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating anonymous class.
        MyAbstractClass a = new MyAbstractClass() {
            void printStr() {
                System.out.println("Hello Anonymous.");
            }
        };

        // Calling method printStr().
        a.printStr();

        // Creating another anonymous class.
        IntefaceDemo i = new IntefaceDemo() {
            @Override
            public void printInterfaceStr() {
                System.out.println("Hello Interface.");
            }
        };

        // Calling method printInterfaceStr().
        i.printInterfaceStr();
    }
}

abstract class MyAbstractClass {
    abstract void printStr();
}

interface IntefaceDemo {
    void printInterfaceStr();
}