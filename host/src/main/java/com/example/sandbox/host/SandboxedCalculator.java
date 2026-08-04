package com.example.sandbox.host;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import run.endive.runtime.Instance;
import run.endive.runtime.TrapException;

public class SandboxedCalculator {

    private final WebImageHostFunctions hostFunctions = new WebImageHostFunctions();

    public int add(int a, int b) {
        hostFunctions.stdoutCapture.setLength(0);

        var module = CalculatorWasm.load();
        var inst = Instance.builder(module)
                .withMachineFactory(CalculatorWasm::create)
                .withImportValues(hostFunctions.toImportValues())
                .withStart(false)
                .build();
        var exp = new CalculatorWrapper_ModuleExports(inst);

        String[] javaArgs = {String.valueOf(a), String.valueOf(b)};
        Object stringArray = exp.arrayStringCreate(javaArgs.length);
        for (int i = 0; i < javaArgs.length; i++) {
            String s = javaArgs[i];
            Object charArray = exp.arrayCharCreate(s.length());
            for (int j = 0; j < s.length(); j++) {
                exp.arrayCharWrite(charArray, j, (int) s.charAt(j));
            }
            Object javaStr = exp.stringFromchars(charArray);
            exp.arrayObjectWrite(stringArray, i, javaStr);
        }

        try {
            exp.main(stringArray);
        } catch (TrapException e) {
            // WebImage calls System.exit() after main() returns
        }

        return Integer.parseInt(hostFunctions.stdoutCapture.toString().trim());
    }

    public MethodHandle asMethodHandle() throws Exception {
        return MethodHandles.lookup()
                .findVirtual(SandboxedCalculator.class, "add",
                        MethodType.methodType(int.class, int.class, int.class))
                .bindTo(this);
    }
}
