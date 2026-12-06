import java.util.*;


class Count_Reverse_Pairs {
    class SegmentTree{
        int[] tree;

        SegmentTree(int n){
            this.tree = new int[(4*n)+2];
        }
    }
    private void update(int[] tree, int i, int start, int end, int idx){
        if(start >= end){
            if(start == end && start == idx) tree[i]++;
            return;
        }

        if(idx >= start && idx <= end){
            tree[i]++;
            int mid = start + (end-start)/2;
            update(tree,2*i+1,start,mid,idx);
            update(tree,2*i+2,mid+1,end,idx);
        }

    }
    private int getSum(int[] tree, int i, int st, int end, int q1, int q2){
        if(q1 > end || q2 < st) return 0;
        if(st >= q1 && q2 >= end) return tree[i];

        int mid = st + (end-st)/2;
        return getSum(tree,2*i+1,st,mid,q1,q2) + getSum(tree,2*i+2,mid+1,end,q1,q2);
    }
    public int countRevPairs(int[] arr) {
        // code here
        int n = arr.length; int count = 0;
        int[][] arr2 = new int[n][2];
        Map<Integer,Integer> map = new HashMap<>();
        SegmentTree st = new SegmentTree(n);
        int[] tree = st.tree;

        for(int i = 0; i < n; i++){
            arr2[i][0] = 2*arr[i];
            arr2[i][1] = i;
        }

        Arrays.sort(arr2, Comparator.comparingDouble(o -> o[0]));
        for(int i = 0; i < n; i++){
            map.put(arr2[i][1],i);
        }
        for(int i = 0; i < n; i++){
            int idx = search(arr2,arr[i],0,n-1);
            if(idx != -1){
                int sum = getSum(tree,0,0,n-1,0,idx);
                count = count + (idx+1) - sum;
            }

            update(tree,0,0,n-1,map.get(i));
        }

        return count;
    }
    private int search(int[][] arr2, int key, int si, int ei){
        int ans = -1;

        while(si <= ei){
            int mid = si + (ei-si)/2;
            if(key > arr2[mid][0]){
                ans = mid;
                si = mid+1;
            }else ei = mid-1;
        }

        return ans;
    }
}