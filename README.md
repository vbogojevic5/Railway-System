# Railway system – cargo reachability

Forward dataflow-style fixpoint analysis: for each station, computes which cargo types might be on a train when it arrives (from the given initial station).

## Run

Pass the input file name as the first argument to the program.

**With Gradle:**

```bash
./gradlew run --args="sample_input.txt"
```

On Windows:

```bash
gradlew.bat run --args="sample_input.txt"
```

**With JAR** (build first with `./gradlew jar` or use `application` to get a runnable JAR):

```bash
java -jar railway.jar sample_input.txt
```

If you run without arguments, the program reads from standard input.

## Output

One line per station (sorted by station id): `station_id: c1 c2 c3 ...` (cargo types that may be on the train on arrival, sorted).
