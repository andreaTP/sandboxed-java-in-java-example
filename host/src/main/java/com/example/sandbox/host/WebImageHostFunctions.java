package com.example.sandbox.host;

import run.endive.runtime.WasmArray;
import run.endive.runtime.WasmStruct;

public class WebImageHostFunctions implements
        CalculatorWrapper_ModuleImports,
        CalculatorWrapper_Interop,
        CalculatorWrapper_Convert,
        CalculatorWrapper_Compat,
        CalculatorWrapper_Jsbody {

    final StringBuilder stdoutCapture = new StringBuilder();

    @Override public CalculatorWrapper_Interop interop() { return this; }
    @Override public CalculatorWrapper_Convert convert() { return this; }
    @Override public CalculatorWrapper_Compat compat() { return this; }
    @Override public CalculatorWrapper_Jsbody jsbody() { return this; }

    // --- Interop ---

    @Override public Object genBacktrace() { return ""; }
    @Override public double performanceNow() { return System.nanoTime() / 1_000_000.0; }
    @Override public double DateNow() { return (double) System.currentTimeMillis(); }
    @Override public void stderrWriterFlush() { }
    @Override public void stdoutWriterFlush() { }
    @Override public void runtimeSetExitCode(int arg0) { }
    @Override public Object getCurrentWorkingDirectory() { return "/sandbox"; }
    @Override public void llog(Object arg0) { }
    @Override public Object formatStackTrace(Object arg0) { return ""; }

    @Override
    public void stdoutWriterPrintChars(Object arg0) {
        if (arg0 instanceof char[] chars) {
            stdoutCapture.append(chars);
        }
    }

    @Override
    public void stderrWriterPrintChars(Object arg0) { }

    // --- Convert ---

    @Override
    public Object proxyCharArray(Object arg0) {
        if (arg0 instanceof WasmStruct s) {
            Object arrObj = s.fieldRef(2);
            if (arrObj instanceof WasmArray arr) {
                char[] chars = new char[arr.length()];
                for (int i = 0; i < chars.length; i++) {
                    chars[i] = (char) (arr.get(i) & 0xFFFF);
                }
                return chars;
            }
        }
        return new char[0];
    }

    // --- Compat ---

    @Override public double f64log(double arg0) { return Math.log(arg0); }

    // --- Jsbody (all identity/pass-through) ---

    @Override public Object _JSValueStringValueString(Object arg0) { return arg0; }
    @Override public Object _JSObjectGetObjectObject(Object arg0, Object arg1) { return null; }
    @Override public Object _JSStringAsStringString(Object arg0) { return arg0; }
    @Override public Object _JSObjectTypeofStringJSString(Object arg0) { return "object"; }
    @Override public Object _JSSymbolReferenceEqualsJSSymbolJSSymbolJSBoolean(Object arg0, Object arg1, Object arg2) { return arg0 == arg1; }
    @Override public Object _JSBooleanJavaBooleanBoolean(Object arg0) { return arg0; }
    @Override public Object _JSNumberJavaDoubleDouble(Object arg0) { return arg0; }
    @Override public Object _JSConversionUnproxyObjectObject(Object arg0, Object arg1) { return arg1; }
    @Override public Object _JSConversionJavaScriptToJavaObjectObject(Object arg0, Object arg1) { return arg1; }
    @Override public Object _JSConversionExtractJavaScriptProxyObjectObject(Object arg0, Object arg1) { return arg1; }
    @Override public Object _JSConversionJavaScriptUndefinedObject(Object arg0) { return "undefined"; }
    @Override public Object _JSConversionAsJavaObjectOrStringObjectObject(Object arg0, Object arg1) { return arg1; }
    @Override public Object _JSConversionExtractJavaScriptStringStringObject(Object arg0, Object arg1) { return arg1; }
    @Override public int _JSFunctionIntrinsicsIsUndefinedObjectZ(Object arg0, Object arg1) { return 0; }
}
