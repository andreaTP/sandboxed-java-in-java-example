I want to demonstrate a poc to anser this:

> I'm not surprised. We had a proposal to add a basic interface to allow for something pluggable but the openjdk guys shot it down. @Andrea Peruffo yes, I would want to wrap a method handle execution or the like in an in JVM sandbox.

One possible way of doing it is to split the project in 2 maven submodules, 1 has a graalvm webImage Java program (let say a "calculation that takes 2 integers and returns an integer").
The other submodule consumes the wasm produced with Endive and show how to invoke it in a fully sandboxed way(ideally we should show the sandbox capabilities somehow ..), Endive should use the compiler and moduleInterface utilities.

Please prepare me a plan and verify that this is the most pragmatic way of showing it, or search on the web for alternatives.
