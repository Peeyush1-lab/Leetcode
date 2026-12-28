class Solution {
    public int myAtoi(String s) {
        long nums = Integer.MIN_VALUE;
        boolean positive = true;
        boolean signSeen = false;

        for(int i = 0; i < s.length(); i++)
        {
            if(nums != Integer.MIN_VALUE && (s.charAt(i) < '0' || s.charAt(i) > '9'))
            {
                return (int)(positive ? nums : -nums);
            }
            else if(nums == Integer.MIN_VALUE)
            {
                if(s.charAt(i) == '-' || s.charAt(i) == '+')
                {
                    if(signSeen)
                        return 0;

                    signSeen = true;

                    if(s.charAt(i) == '-')
                    {
                        positive = false;
                    }
                }
                else
                {
                    if(s.charAt(i) == ' ' && !signSeen)
                    {
                        continue;
                    }
                    else if(s.charAt(i) < '0' || s.charAt(i) > '9')
                    {
                        nums = 0;
                        break;
                    }
                    else
                    {
                        nums = s.charAt(i) - '0';
                    }
                }
            }
            else
            {
                nums = nums * 10 + (s.charAt(i) - '0');
            }

            if(positive && nums > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;

            if(!positive && -nums < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;
        }

        if(nums == Integer.MIN_VALUE)
            return 0;

        return (int)(positive ? nums : -nums);
    }
}