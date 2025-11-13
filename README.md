# MST Edge Removal & Reconnection

## Project Overview
This Java project demonstrates the efficient handling of edge removal from a Minimum Spanning Tree (MST) and finding a replacement edge to maintain tree connectivity.
Implements Kruskal's MST, removes highest-weight edge, finds components, reconnects with minimal replacement edge.


---

## Algorithm Details

| Step | Algorithm | Time Complexity |
|------|---------|-----------------|
| 1. Build MST | **Kruskal** + **Union-Find** | `O(E log E)` |
| 2. Remove edge | Scan MST | `O(V-1)` |
| 3. Find components | **DFS** on MST edges | `O(V + E)` |
| 4. Find replacement | Linear scan of all edges | `O(E)` |
| 5. Reconnect & verify | Add edge + DFS | `O(V + E)` |

> **Total**: `O(E log E)` dominated by sorting.

## 1. MST Construction

### Algorithm: Kruskal's Algorithm
- Data Structure: Union-Find (Disjoint Set) with path compression and union by rank
- Time Complexity: O(E log E) where E is the number of edges

## 2. Edge Removal

- Removes an edge from the MST (demonstration uses maximum weight edge)
- Results in two disconnected components

## 3. Component Detection

### Algorithm: Depth-First Search (DFS)
- Identifies all connected components after edge removal
- Time Complexity: O(V + E) where V is vertices and E is edges

## 4. Replacement Edge Finding

- Searches for minimum weight edge connecting the two components
- Ensures the new MST remains minimum
- Time Complexity: O(E)

---

## Implementation Details
### Edge Class

- Implements Comparable for sorting by weight
- Includes equals() and hashCode() for undirected edges
- Provides readable toString() output

### Graph Class

- Union-Find: Efficient cycle detection during MST construction
- Path Compression: Optimizes find operations
- Union by Rank: Balances tree height for better performance

### MSTEdgeRemoval Class

- Main driver program with clear step-by-step demonstration
- Formatted output for easy understanding
- Verification of tree connectivity after reconnection

## How to Run

```powershell
# Windows PowerShell
javac src/*.java
java -cp src MSTEdgeRemoval