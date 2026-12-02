class Solution {
    class Union {
        int[] par;
        int[] size;

        public Union(int n) {
            par = new int[n];
            size = new int[n];

            for(int i = 0; i < n; i++) {
                par[i] = i;
                size[i] = 1;
            }
        }

        public void union(int a, int b) {
            int pa = find(a);
            int pb = find(b);

            if(pa == pb) return;

            if(size[pa] >= size[pb]) {
                par[pb] = pa;
                size[pa] += size[pb];
            } else {
                par[pa] = pb;
                size[pb] += size[pa];
            }
        }

        public int find(int u) {
            if(par[u] == u) return u;
            return par[u] = find(par[u]);
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        Union un = new Union(n);

        for(List<Integer> p : pairs) {
            un.union(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> m = new HashMap<>();

        for(int i = 0; i < n; i++) {
            int p = un.find(i);
            m.computeIfAbsent(p, k -> new ArrayList<>()).add((int)s.charAt(i));
        }

        for(List<Integer> l : m.values()) {
            Collections.sort(l);
        }

        char[] ch = new char[n];
        int[] idx = new int[n];

        for(int i = 0; i < n; i++) {
            int k = un.find(i);
            List<Integer> lt = m.get(k);

            ch[i] = (char)(int)lt.get(idx[k]);
            idx[k]++;
        }

        return new String(ch);
    }
}