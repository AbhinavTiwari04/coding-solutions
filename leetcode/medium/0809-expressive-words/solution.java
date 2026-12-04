class Solution {
    public int expressiveWords(String ref, String[] words) {
        int c=0;
        for(String a:words)
            if(expresso(a,ref))c++;
        return c;
    }
    public boolean expresso(String a, String ref){
        int l=0,r=0;
        while(l<a.length()){
            //workstation string
            int t=1;
            char x=a.charAt(l);
            while(l<a.length()-1 && a.charAt(l)==a.charAt(l+1)){
                l++;
                t++;
            }
            // master string
            int t2=0;
            while(r<ref.length()){
                if(ref.charAt(r)!=x)break;
                t2++;
                r++;
            }
            r--;
            
            if(t2==2 && t!=t2)return false;
            if(t>t2)return false;
            
            l++;r++;  
        }
        if(r<ref.length())return false;
        return true;
    }
}