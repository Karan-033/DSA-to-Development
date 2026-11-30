# Date 29 Nov 2026
# Session 6

## Topic - Bubble Sort in Java

Bubble Sort repeatedly compares two neighbouring elements and swaps them when they are in the wrong order.  

  ![Bubble-Sort-Example](../assets/Bubble-sort.png)

### How Bubble Sort works  
Let's sort this array:

<code>{5, 3, 8, 1}</code>

Pass 1
| Comparison	| Action	| Array |
|:---|:---|:---|
|5 vs 3	|Swap	|3, 5, 8, 1 |
|5 vs 8	|No swap	|3, 5, 8, 1 |
|8 vs 1	|Swap	|3, 5, 1, 8  |

After Pass 1, the largest element, 8, has reached the end.

Pass 2
| Comparison	| Action	| Array |
|:---|:---|:---|
|3 vs 5	|No swap	|3, 5, 1, 8 |
|5 vs 1	|Swap	|3, 1, 5, 8 |

Pass 3
| Comparison	| Action	| Array |
|:---|:---|:---|
|3 vs 1	|Swap	|1, 3, 5, 8 |

Sorted
 {1, 3, 5, 8}

The important observation: after each pass, the largest remaining unsorted element reaches its correct position at the end. Therefore, we can reduce the inner loop's range.

### Java implementation structure
Here is the structure. You will complete the swap and printing logic yourself.
```java
  public class BubbleSort {

    static void bubbleSort(int[] arr) {

        int n = arr.length;

        for (int pass = 0; pass < n - 1; pass++) {

            for (int i = 0; i < n - 1 - pass; i++) {

                if (arr[i] > arr[i + 1]) {

                    // Swap adjacent elements here

                }
            }

            // Print array after each pass
          }
      }
  }
```

Pay special attention to:
- <code>arr[i] > arr[i + 1]</code>: determines whether a swap is needed.
- <code>i < n - 1 - pass</code>: avoids comparing elements already placed at the end.
- <code>pass</code>: counts completed passes.

### Time and space complexity
| Case	| Time complexity |
|:---|:---|
|Best case — basic version without early exit	|O(n²) |
|Average case	|O(n²) |
|Worst case	|O(n²) |
|Auxiliary space	|O(1) |

An optional <code>swapped</code> flag can stop the algorithm early if a pass makes no swaps. With that optimization, the best case becomes O(n).
