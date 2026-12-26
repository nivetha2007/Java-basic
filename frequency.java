package javastring;

public class frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[] = {"apple", "banana", "apple", "cat", "banana", "apple"};
        int n = arr.length;
        boolean visited[] = new boolean[n];
        for(int i= 0;i<n; i++) {
            if(visited[i]) {
                continue;
            }
            int count = 1;
            for(int j= i+1; j<n; j++) {
                if(arr[i].equals(arr[j])) {
                    count++;
                    visited[j] = true;
                }
            }
            System.out.println(arr[i] + " = " + count);
        }
    }

	}


