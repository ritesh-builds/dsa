package recursion;

class MergeSort {
    public static void mergeSort(int arr[], int l, int r) {
        // base case..
        int s = l;
        int e = r;
        if(s >= e){
            // invalid array..
            return;
        }

        // break into 2 halves..
        int mid = (s + e)/2;
        // lets sort the left array..
        mergeSort(arr, s, mid);
        // lets sort the right array..
        mergeSort(arr, mid+1, e);
        // merge both the halves..
        merge(arr, s, e, mid);
    }
    
    static void merge(int[] arr, int s, int e, int mid){
        int[] a = new int[mid-s+1];
        for(int i = 0; i < a.length; i++){
            a[i] = arr[s+i];
        }
        
        int[] b = new int[e-mid];
        for(int i = 0; i < b.length; i++){
            b[i] = arr[mid+1+i];
        }
        
        mergeArray(a, b, arr, s);
    }
    
    static void mergeArray(int[] a, int[] b, int[] c, int s){
        int lengthA = a.length;
                int lengthB = b.length;

                int i = 0;
                int j = 0;
                int k = s;

                while (i < lengthA && j < lengthB) {
                    if(a[i] < b[j]){
                        c[k] = a[i];
                        i++; k++;
                    }   

                    else {
                        c[k] = b[j];
                        j++; k++;
                    }       
                }

                while(i < lengthA){
                    c[k] = a[i];
                    k++; i++;
                }

                while(j < lengthB){
                    c[k] = b[j];
                    k++; j++;
                }
    }
}