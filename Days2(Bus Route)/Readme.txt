# 🚍 Bus Routes - LeetCode 815 (Hard)

## 📌 Problem Summary
You are given multiple bus routes. Each route contains bus stops that a bus visits in a loop.

You start from a source stop and want to reach a target stop.

👉 Task: Find the minimum number of buses required to reach the target.
👉 If not possible, return -1.

---

## 💡 Key Idea (Simple Understanding)

Instead of directly moving stop-to-stop, think like this:

- Each bus connects multiple stops
- You can switch buses at common stops
- We need the minimum number of bus changes

👉 This is a **Graph + BFS (Breadth First Search)** problem

---

## 🧠 Approach (Step by Step)

### Step 1: Create Mapping
Create a map:
Stop → List of buses passing through that stop

Example:
routes = [[1,2,7], [3,6,7]]

Map:
1 → [0]
2 → [0]
7 → [0,1]
3 → [1]
6 → [1]

---

### Step 2: BFS Initialization
- Start from source stop
- Use a queue for BFS
- Keep track of:
  ✔ visited stops
  ✔ visited buses

---

### Step 3: BFS Traversal
- For each stop:
  → Find all buses available at that stop
  → For each bus:
      - If not visited, explore it
      - Visit all stops of that bus

---

### Step 4: Check Target
- If any stop == target → return number of buses taken

---

### Step 5: If Not Found
- Return -1

---

## 🔁 Dry Run Example

Input:
routes = [[1,2,7], [3,6,7]]
source = 1
target = 6

Steps:
- Start at stop 1
- Take Bus 0 → reach stops [1,2,7]
- From stop 7 → take Bus 1
- Reach stop 6

Answer = 2 buses

---

## ⚙️ Code (Java)

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        
        if (source == target) return 0;
        
        Map<Integer, List<Integer>> map = new HashMap<>();
        
        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                map.computeIfAbsent(stop, k -> new ArrayList<>()).add(i);
            }
        }
        
        Queue<Integer> q = new LinkedList<>();
        q.offer(source);
        
        Set<Integer> visitedStops = new HashSet<>();
        Set<Integer> visitedBuses = new HashSet<>();
        
        visitedStops.add(source);
        
        int buses = 0;
        
        while (!q.isEmpty()) {
            int size = q.size();
            buses++;
            
            while (size-- > 0) {
                int currStop = q.poll();
                
                if (!map.containsKey(currStop)) continue;
                
                for (int bus : map.get(currStop)) {
                    
                    if (visitedBuses.contains(bus)) continue;
                    visitedBuses.add(bus);
                    
                    for (int nextStop : routes[bus]) {
                        
                        if (nextStop == target) return buses;
                        
                        if (!visitedStops.contains(nextStop)) {
                            visitedStops.add(nextStop);
                            q.offer(nextStop);
                        }
                    }
                }
            }
        }
        
        return -1;
    }
}

---

## ⏱️ Complexity

Time Complexity: O(N)  
(Where N = total number of stops)

Space Complexity: O(N)

---

## 🎯 Key Learnings

✔ Convert real-world problem into graph  
✔ Use BFS for minimum steps  
✔ Avoid revisiting (important optimization)  

---

## 🚀 Conclusion

This problem teaches how to:
- Think in terms of buses instead of stops
- Use BFS for shortest path
- Handle large input efficiently

---

🔥 Day 2 / 90 Days of Coding Challenge