1class Solution {
2    public int countPrimes(int n) {
3       int total_prime_numbers = 0;
4            int[] primeArray = new int[n];
5            for(int i=2 ; i<n ; i++) primeArray[i] = 1;
6            for(int k = 2 ; k<(Math.sqrt(n)) ; k++){
7                if(primeArray[k] == 1){
8                    for(int j = k*k ; j<n ; j+=k) primeArray[j] = 0;
9                }
10            }
11            for(int g = 2 ; g<n ; g++) {
12                if(primeArray[g] == 1) total_prime_numbers++;
13            }
14            return total_prime_numbers;
15        }  
16    }