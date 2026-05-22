import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {

    // FIX: int is not thread-safe in multi-threaded environments.
    // Multiple threads updating processedCount simultaneously
    // causes race conditions and lost updates.
    private final AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records)
            throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {

            executor.submit(() -> {

                processRecord(record);

                // FIX: Atomic increment guarantees thread-safe updates
                processedCount.incrementAndGet();
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {

        // FIX: Retrieve AtomicInteger value safely
        return processedCount.get();
    }

    private void processRecord(StatementRecord record) {
        // Existing business logic
    }
}
