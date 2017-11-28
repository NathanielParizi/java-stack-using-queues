# Stack using queues in Java

A stack removes the newest item first. This implementation uses two FIFO queues and keeps the active queue in stack order, with the newest item at the front.

To push 30 onto a stack containing 20 above 10, enqueue 30 in the empty spare queue. Transfer 20 and then 10 from the active queue to the spare queue. Swap the queue references. The new active queue now reads 30, 20, 10 from front to back, and the spare queue is empty again. A pop removes the front item. A top reads it without removing it.

## Big O complexity

| Operation | Worst-case time |
| --- | --- |
| Push onto a stack of n elements | O(n) |
| Pop, top, or isEmpty | O(1) |

A push transfers each existing element once. Across those transfers, the backing array can grow geometrically, which still takes O(n) total time for the push. The queues store O(n) elements. Their backing arrays can retain O(m) capacity after pops, where m is the largest stack size reached. Pop and top throw NoSuchElementException on an empty stack.

## Run

```sh
javac StackUsingQueues.java
java StackUsingQueues
```

Expected output

```text
20
20
30
10
true
```
