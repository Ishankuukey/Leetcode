class Solution {
public:
int secondHighest(string s) {
int n = s.size();
int mx = -1, smax = -1; // If there is no digit in string return -1, so we intialize with -1;
for(int i=0;i<n;i++){
if(s[i]>='0' && s[i]<='9'){
int d = s[i] - '0';
if(mx < d){
smax = mx;
mx = d;
}
else if(smax < d && d!=mx) smax = d;
}
}
return smax;
}
};