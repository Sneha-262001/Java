package String;

public class ReverseWithMaintaingSpace {
	public static void main(String[] args) {
		String s="India is my country";
        String s1=s.replace(" ","");
        String rev=new StringBuilder(s1).reverse().toString();
        
        String res="";
        int j=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                res=res+' ';
            }
            else{
                res=res+rev.charAt(j);
                j++;
            }
        }
        System.out.println(res);
	}

}
