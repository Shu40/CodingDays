class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        
        if (source == target) return 0;
        
        // stop -> buses map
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
            buses++; // ek level = ek bus
            
            while (size-- > 0) {
                int currStop = q.poll();
                
                // is stop pe kaunsi buses milti hai
                if (!map.containsKey(currStop)) continue;
                
                for (int bus : map.get(currStop)) {
                    
                    if (visitedBuses.contains(bus)) continue;
                    visitedBuses.add(bus);
                    
                    // us bus ke saare stops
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