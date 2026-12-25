1class Solution {
2    public double[] convertTemperature(double celsius) {
3        double kelvin = celsius + 273.15;
4        double fahrenheit = (celsius*1.80)+ 32.00;
5        double[] ans = {kelvin , fahrenheit};
6        return ans;
7    }
8}