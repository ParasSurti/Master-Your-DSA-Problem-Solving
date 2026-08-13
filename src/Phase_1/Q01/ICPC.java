package Phase_1.Q01;

public class ICPC
{
    int sum = 0;
    public ICPC(String problem)
    {
        sum = totalballoon(problem,0,0);
    }
    public int totalballoon(String str, int i, int sum)
    {
        if(i >= str.length()) return sum;
        char ch = Character.toUpperCase(str.charAt(i));
        if(hasAppearedBefore(ch,str,i - 1)) sum += 1;
        else sum += 2;
        return totalballoon(str,i + 1,sum);
    }
    public boolean hasAppearedBefore(char ch, String str, int i )
    {
        if(i < 0) return true;
        if(ch == Character.toUpperCase(str.charAt(i))) return false;
        return hasAppearedBefore(ch,str,i - 1);
    }
}
