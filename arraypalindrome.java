public class arraypalindrome{
public static void main(String[] args){

int [] a= {1,2,3,2,1};


int left=0;
int right=(a.length-1);

while(left<right){
	
if(a[left] != a[right]){
System.out.println(" is not  palindrome");
break;
}
else{
left ++;
right --;
}
}

System.out.println(" is  palindrome");
}
}
