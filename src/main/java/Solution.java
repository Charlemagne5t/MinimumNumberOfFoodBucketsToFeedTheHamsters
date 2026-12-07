class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int res = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                if (i != 0) {
                    if (arr[i - 1] == 'F') {
                        continue;
                    } else if (arr[i - 1] == 'H' && (i == n - 1 || arr[i + 1] == 'H')) {
                        return -1;
                    } else if (arr[i - 1] == 'H' && i != n - 1 && arr[i + 1] == '.') {
                        res++;
                        arr[i + 1] = 'F';
                        continue;
                    } else if (i != n - 1 && arr[i + 1] == '.') {
                        arr[i + 1] = 'F';
                        res++;
                        continue;
                    } else if (arr[i - 1] == '.') {
                        res++;
                    }
                } else {
                    if (i == n - 1 || arr[i + 1] == 'H') {
                        return -1;
                    } else if (arr[i + 1] == '.') {
                        arr[i + 1] = 'F';
                        res++;
                    }
                }
            }
        }

        return res;
    }
}