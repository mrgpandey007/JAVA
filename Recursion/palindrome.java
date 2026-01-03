class palindrome {
	
	
	public static void main(String[] args) {
	String s="A man,a plan, a canal: Panama";
	StringBuilder snew=new StringBuilder();
        for(char c:s.toCharArray()) {
            if((c>='a' && c<='z') || (c>='A' && c<='Z')) {
                if(c>='A' && c<='Z'){
                    snew.append((char)(c+32));
                } else {
                    snew.append(c);
                }
            }
        }
	System.out.println(snew.toString());
        String ans=snew.toString(),rev=snew.reverse().toString();
        System.out.println(ans.equals(rev));
	}
	
	
}