class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int second_lar = -1;
        for(int i = 0; i<s.length(); i++)
        {
            char ch = s.charAt(i);
            if(Character.isDigit(ch))
            {
                int num = ch - '0';
                if(num>largest)
                {
                    second_lar = largest;
                    largest = num;
                }
                else if(num<largest && num>second_lar)
                {
                    second_lar = num;
                }
            }
        }
        return second_lar;
    }
}