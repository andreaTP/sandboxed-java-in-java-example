package com.example.sandbox.host;

import java.lang.invoke.MethodHandle;

public class Main {

    public static void main(String[] args) throws Throwable {
        var calculator = new SandboxedCalculator();
        MethodHandle sandboxedAdd = calculator.asMethodHandle();

        System.out.println("MethodHandle type: " + sandboxedAdd.type());

        int result = (int) sandboxedAdd.invoke(2, 3);
        System.out.println("sandboxedAdd.invoke(2, 3) = " + result);

        result = (int) sandboxedAdd.invoke(100, 200);
        System.out.println("sandboxedAdd.invoke(100, 200) = " + result);
    }
}
