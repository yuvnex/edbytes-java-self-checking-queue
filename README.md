\# Self-Checking a Class Without JUnit



\## Objective



Develop plain Java checks for a fictional help-desk ticket queue, identify a planted bug and verify the corrected implementation without using JUnit.



\## Concepts Used



\- Java Collections

\- ArrayList

\- FIFO Queue

\- Exception Handling

\- Lambda Expressions

\- Unit Testing

\- Boundary Testing

\- Debugging

\- Process Exit Status



\## How to Compile and Run



```bash

javac ticket\_queue.java self\_check.java

java SelfCheck

```



\## Checks Implemented



| Check | Purpose |

|---|---|

| New queue is empty | Verify initial queue state |

| Size after one add | Verify ticket insertion |

| Serving order | Verify FIFO behaviour |

| Size after next() | Verify ticket removal |

| Full queue | Verify capacity restriction |

| Blank ticket | Verify input validation |

| Empty queue | Verify exception handling |



\## The Bug I Found



The serving-order check failed because the next() method removed the last ticket instead of the first ticket.



Incorrect implementation:



```java

return tickets.remove(tickets.size() - 1);

```



This implemented LIFO behaviour instead of the required FIFO behaviour.



Corrected implementation:



```java

return tickets.remove(0);

```



Removing the element at index 0 ensures that the oldest ticket is served first.



\## Test Results



| Test Stage | Passed | Failed |

|---|---:|---:|

| Initial checks | 2 | 0 |

| Before bug fix | 6 | 1 |

| After bug fix | 7 | 0 |



\## Exit Status



\- 0: All checks passed.

\- 1: One or more checks failed.



\## Final Result



```text

7 passed, 0 failed, 7 checks in total.

Exit status: 0

```



\## Learning Outcome



A failing order check can expose a LIFO implementation where FIFO is required; an exit status makes failures visible to scripts.

