package com.rvg.ReactiveProgramming.tutorials;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * ReactiveTutorial demonstrates basic usage patterns of Project Reactor's Mono and Flux.
 *
 * <p>This class provides several small example methods that create and transform reactive
 * streams, such as creating a Mono, creating Flux instances from arrays and collections,
 * mapping elements, and flattening asynchronous sequences with flatMap. The methods
 * return cold publishers (they do not execute until subscribed to).</n *
 * <p>Intended as a learning/demo utility. Run the {@code main} method to subscribe to each
 * example and print the emitted values to standard output.
 */
public class ReactiveTutorial {

    /**
     * Create a Mono that emits a single greeting string and logs Reactor signals.
     *
     * @return a Mono that emits the string "Hello, Reactive World!"
     */
    private Mono<String> testMono() {
        return Mono.just("Hello, Reactive World!")
                .log();
    }

    /**
     * Create a Mono that collects a range of integers into a List.
     *
     * @return a Mono that emits a List of integers from 1 to 10
     */
    private Mono<List<Integer>> testMonoCollect() {
        return Flux.range(1, 10)
                .collectList();
    }

    /**
     * Create a Flux that emits integers from 1 to 10, delays each emission by 1 second,
     * and buffers the emitted integers into lists of size 3.
     *
     * @return a Flux that emits lists of integers
     */
    private Flux<List<Integer>> testBuffer() {
        return Flux.range(1, 10)
                .delayElements(Duration.ofMillis(1000))
                .buffer(3);
    }

    /**
     * Create a Flux that emits a short sequence of words and logs Reactor signals.
     *
     * @return a Flux that emits the words "Hello", "from", "Reactive", "Programming"
     */
    private Flux<String> testFlux() {
        return Flux.just("Hello", "from", "Reactive", "Programming")
                .log();
    }

    /**
     * Create a Flux from an array of words and log Reactor signals.
     *
     * @return a Flux that emits the contents of a String array
     */
    private Flux<String> testFluxFromArray() {
        String[] words = {"This", "is", "a", "Flux", "from", "an", "array"};
        return Flux.fromArray(words)
                .log();
    }

    /**
     * Create a Flux from a List of words and log Reactor signals.
     *
     * @return a Flux that emits the elements of a List&lt;String&gt;
     */
    private Flux<String> testFluxFromList() {
        java.util.List<String> wordList = java.util.Arrays.asList("This", "is", "a", "Flux", "from", "a", "list");
        return Flux.fromIterable(wordList)
                .log();
    }

    /**
     * Demonstrate a simple synchronous transformation using {@code map}.
     * Each input word is converted to upper-case.
     *
     * @return a Flux that emits the upper-cased versions of the input words
     */
    private Flux<String> testFluxMap() {
        return Flux.just("apple", "banana", "cherry")
                .map(String::toUpperCase)
                .log();
    }

    /**
     * Demonstrate {@code flatMap} which can transform each element into a reactive
     * sequence and flatten the results into a single Flux. Here each word is
     * converted to two uppercase variants with appended indices.
     *
     * @return a Flux that emits two transformed values for each input word (e.g. "CAT1", "CAT2")
     */
    private Flux<String> testFlatMap() {
        return Flux.just("cat", "dog")
                .flatMap(word -> Flux.just(word.toUpperCase(Locale.ROOT) + "1", word.toUpperCase(Locale.ROOT) + "2"))
                .log();
    }

    /**
     * Demonstrate the {@code skip} operator which skips a specified number of elements
     * from the start of the sequence.
     *
     * @return a Flux that emits words after skipping the first two
     */
    private Flux<String> testSkip() {
        return Flux.just("one", "two", "three", "four", "five", "six")
                .skip(2);
    }

    /**
     * Demonstrate the {@code delayElements} operator which introduces a delay
     * between the emission of each element in the sequence.
     *
     * @return a Flux that emits elements with a 1-second delay between each
     */
    private Flux<String> testDelayElements() {
        return Flux.just("A", "B", "C", "D")
                .delayElements(Duration.ofSeconds(1))
                .log();
    }

    /**
     * Demonstrate the {@code range} operator which generates a sequence of integers.
     *
     * @return a Flux that emits integers from 1 to 5
     */
    private Flux<Integer> testRange() {
        return Flux.range(1, 5)
                .log();
    }

    /**
     * Demonstrate the {@code generate} method to create a Flux that emits
     * integers from 0 to 10 using stateful generation.
     *
     * @return a Flux that emits integers from 0 to 10
     */
    private Flux<Integer> testGenerateNumbers() {
        return Flux.generate(
                () -> 0, // initial state
                (state, sink) -> {
                    assert state != null;
                    sink.next(state);
                    if (state >= 10) {
                        sink.complete();
                    }
                    return state + 1; // new state
                }
        );
    }

    /**
     * Demonstrate the {@code concat} operator which concatenates two Flux sequences.
     *
     * @return a Flux that emits numbers from the first Flux followed by numbers from the second Flux
     */
    private Flux<Integer> testConcatExample() {
        Flux<Integer> flux1 = Flux.range(1,  30);
        Flux<Integer> flux2 = Flux.range(100, 300);
        return Flux.concat(flux1, flux2);
    }

    /**
     * Demonstrate the {@code merge} operator which merges two Flux sequences,
     * interleaving their emitted items based on availability.
     *
     * @return a Flux that emits numbers from both Fluxes as they become available
     */
    private Flux<Integer> testMergeExample() {
        Flux<Integer> flux1 = Flux.range(1,  20).delayElements(Duration.ofMillis(50));
        Flux<Integer> flux2 = Flux.range(50, 100).delayElements(Duration.ofMillis(30));
        return Flux.merge(flux1, flux2);
    }

    /**
     * Demonstrate the {@code zip} operator which combines two Flux sequences
     * by pairing their emitted items into Tuples.
     *
     * @return a Flux that emits Tuples containing paired items from both Fluxes
     */
    private Flux<Tuple2<Integer, Integer>> testZipExample() {
        Flux<Integer> flux1 = Flux.range(1,  5)
                .delayElements(Duration.ofMillis(500));
        Flux<Integer> flux2 = Flux.range(100, 105)
                .delayElements(Duration.ofMillis(300));
        return Flux.zip(flux1, flux2);
    }

    /**
     * Create a Mono that collects a range of integers into a Map,
     * where each integer maps to its square.
     *
     * @return a Mono that emits a Map of integers to their squares
     */
    private Mono<Map<Integer, Integer>> testMapCollection() {
        return Flux.range(1, 10)
                .collectMap(integer -> integer, integer -> integer * integer);

    }

    /**
     * Demonstrate the use of various {@code doOn} functions to add side-effect
     * behavior at different stages of the Flux lifecycle.
     *
     * @return a Flux that emits integers from 1 to 5 with side-effect logging
     */
    private Flux<Integer> testDoFunctions() {
        return Flux.range(1, 5)
            .doOnSubscribe(subscription -> System.out.println("Subscription started"))
            .doOnNext(number -> System.out.println("Emitting number: " + number))
            .doOnComplete(() -> System.out.println("Emission complete"));
    }

    /**
     * Demonstrate the use of various {@code doOn} functions to add side-effect
     * behavior at different stages of the Flux lifecycle, including error handling.
     *
     * @return a Flux that emits integers from 1 to 5 with side-effect logging and error handling
     */
    private Flux<Integer> testDoFunctionsWithError() {
        return Flux.range(1, 5)
            .map(number -> {
                if (number == 3) {
                    throw new RuntimeException("Error on number 3");
                }

                return number;
            })
            .doOnSubscribe(subscription -> System.out.println("Subscription started"))
            .doOnNext(number -> System.out.println("Emitting number: " + number))
            .doOnError(error -> System.out.println("Error occurred: " + error.getMessage()))
            .doOnComplete(() -> System.out.println("Emission complete"));
    }

    /**
     * Demonstrate the {@code doOnCancel} operator which adds side-effect behavior
     * when a subscription is cancelled.
     *
     * @return a Flux that emits integers from 1 to 10 and logs cancellation
     */
    private Flux<Integer> testDoOnCancelExample() {
        return Flux.range(1, 10)
            .doOnCancel(() -> System.out.println("Flux was cancelled"));
    }

    /**
     * Demonstrate error handling in a Flux using {@code onErrorResume} to
     * provide a fallback value when an error occurs.
     *
     * @return a Flux that emits integers from 1 to 5, with error handling for number 3
     */
    private Flux<Integer> testErrorHandlingExample() {
        return Flux.range(1, 5)
            .map(number -> {
                if (number == 3) {
                    throw new RuntimeException("Error on number 3");
                }

                return number;
            })
            .onErrorResume(error -> {
                System.out.println("Handling error: " + error.getMessage());
                return Flux.just(-1); // Emit a fallback value
            });
    }

    /**
     * Main entry point that subscribes to each example publisher and prints received items.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) throws InterruptedException {
        ReactiveTutorial reactiveTutorial = new ReactiveTutorial();
        reactiveTutorial.testMono()
            .subscribe(message -> System.out.println("Received message: " + message));

        reactiveTutorial.testFlux()
            .subscribe(word -> System.out.println("Received word: " + word));

        reactiveTutorial.testFluxFromArray()
            .subscribe(word -> System.out.println("Received word from array: " + word));

        reactiveTutorial.testFluxFromList()
            .subscribe(word -> System.out.println("Received word from list: " + word));

        reactiveTutorial.testFluxMap()
            .subscribe(word -> System.out.println("Received mapped word: " + word));

        reactiveTutorial.testFlatMap()
            .subscribe(word -> System.out.println("Received flatMapped word: " + word));

        reactiveTutorial.testSkip()
            .subscribe(word -> System.out.println("Received after skip: " + word));

        reactiveTutorial.testDelayElements()
            .subscribe(word -> System.out.println("Received delayed element: " + word));

        reactiveTutorial.testRange()
            .subscribe(number -> System.out.println("Received number from range: " + number));

        reactiveTutorial.testGenerateNumbers()
            .subscribe(number -> System.out.println("Generated number: " + number));

        reactiveTutorial.testConcatExample()
            .subscribe(number -> System.out.println("Concatenated number: " + number));

        reactiveTutorial.testMergeExample()
            .subscribe(number -> System.out.println("Merged number: " + number));

        reactiveTutorial.testZipExample()
            .subscribe(number -> System.out.println("Zipped number: " + number));

        reactiveTutorial.testMonoCollect()
            .subscribe(list -> System.out.println("Collected list: " + list));

        reactiveTutorial.testBuffer()
            .subscribe(list -> System.out.println("Buffered list: " + list));

        reactiveTutorial.testMapCollection()
            .subscribe(list -> System.out.println("Mapped collection list: " + list));

        reactiveTutorial.testDoFunctions()
            .subscribe(number -> System.out.println("Do function number: " + number));

        reactiveTutorial.testDoFunctionsWithError()
            .subscribe(
                number -> System.out.println("Do function with error number: " + number),
                error -> System.out.println("Subscription received error: " + error.getMessage())
            );

        reactiveTutorial.testDoOnCancelExample()
            .subscribe(number -> {
                System.out.println("DoOnCancel number: " + number);
                if (number == 5) {
                    System.out.println("Cancelling subscription at number: " + number);
                    throw new RuntimeException("Cancelling subscription");
                }
            },
            error -> System.out.println("Subscription received error: " + error.getMessage())
        );

        reactiveTutorial.testErrorHandlingExample()
            .subscribe(
                number -> System.out.println("Error handling number: " + number),
                error -> System.out.println("Subscription received error: " + error.getMessage())
            );

        Thread.sleep(10000); // Sleep to allow delayed elements to be printed
    }
}
