public class Duplicate{
public static void main(String[]args){
int numbers[]={5,10,5,20,10};
System.out.println("Dupicate records");
for(int i=0;i<numbers.length;i++){
for(int j=i+1;j<numbers.length;j++){
if(numbers[i]==numbers[j]){
System.out.println(numbers[i]);
break;
       }
     }
   }
 }
}
