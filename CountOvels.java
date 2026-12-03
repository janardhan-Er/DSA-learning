import java.util.*;
public class CountOvels 
{
    public static void main(String[] args) 
    {
        char[]arr={'a','p','p','l','e'};  
        CountOvels obj=new CountOvels();
        int[] count=obj.getOvelsandConsolentCount(arr);
        System.out.println(Arrays.toString(count));

    }

    public int[] getOvelsandConsolentCount(char[] arr)
    {
        int ovelCount=0;
        int consolentCount=0;
        for(int i=0;i<arr.length;i++)
        {
            Character.toLowerCase(arr[i]);
            if(arr[i]=='a'||arr[i]=='e'||arr[i]=='i'||arr[i]=='o'||arr[i]=='u')
            {
                ovelCount++;
            }
            else{
                consolentCount++;
            }
        }

        int[]res={ovelCount,consolentCount};
        return res;
    }
    
}
