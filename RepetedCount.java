public class RepetedCount 
{
    public static void main(String[] args) 
    {
        char[] arr={'b','a','n','a','n','a',};  
        char a='a';  
        int count=getRepetedCount(arr, a);
        System.out.println(count);
    }    

    public static int getRepetedCount(char[]arr,char a)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=Character.toLowerCase(arr[i]);
            if(a==arr[i])
            {
                count++;
            }
        }
        return count;
    }
}
