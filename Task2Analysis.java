public class Task2Analysis {

    /*
     * 1. What is the exact cause of ConcurrentModificationException in Java?
     *
     * ConcurrentModificationException occurs when a collection
     * is structurally modified while it is being iterated using
     * an Iterator, enhanced for-loop, or stream, except through
     * the iterator's own remove() method.
     */

    /*
     * 2. What code pattern at line 142 most likely triggered this error?
     *
     * Example:
     *
     * for (Transaction t : transactions) {
     *     if (condition) {
     *         transactions.remove(t);
     *     }
     * }
     *
     * Removing elements directly from the collection while iterating
     * triggers ConcurrentModificationException.
     */

    /*
     * 3. Provide the minimal code change that resolves this safely.
     *
     * Use iterator.remove() instead of collection.remove().
     *
     * Example:
     *
     * Iterator<Transaction> itr = transactions.iterator();
     *
     * while (itr.hasNext()) {
     *     Transaction t = itr.next();
     *
     *     if (condition) {
     *         itr.remove();
     *     }
     * }
     */
}
