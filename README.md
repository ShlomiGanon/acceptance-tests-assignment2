# Acceptance tests - final projects system

Acceptance tests for the final projects management system (assignment 2).
The system itself is not written yet, so the tests reach it through a
bridge interface and currently run against a proxy bridge.

## Running

You need JDK 11 or newer, nothing else.

Windows:

    run-tests.bat

Linux / macOS:

    ./run-tests.sh

The proxy bridge is used by default. Add -Dbridge=Real to run against
the real bridge, which is still an empty skeleton.
