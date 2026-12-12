class Solution {
    public int matrixScore(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int score=0;
        for(int i=0;i<m;i++)
        {
            StringBuilder c=new StringBuilder();
            StringBuilder t=new StringBuilder();
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==0)
                {
                    c.append(1);
                }
                else
                {
                    c.append(0);
                }
                t.append(grid[i][j]);
                if(t.length()==n)
                {
                if(check(c.toString(),t.toString()))
                {
                    change(i,t.length(),grid,m,n,true);
                }
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            StringBuilder c=new StringBuilder();
            StringBuilder t=new StringBuilder();
            for(int j=0;j<m;j++)
            {
                if(grid[j][i]==0)
                {
                    c.append(1);
                }
                else
                {
                    c.append(0);
                }
                t.append(grid[j][i]);
                if(t.length()==m)
                {
                if(checkCol(c.toString(),t.toString()))
                {
                    change(i,t.length(),grid,m,n,false);
                }
                }
            }
        }
        for(int i=0;i<m;i++)
        {
            StringBuilder t=new StringBuilder();
            for(int j=0;j<n;j++)
            {
                t.append(grid[i][j]);
                if(t.length()==n)
                {
                    score+= Integer.parseInt(t.toString(), 2);
                }
            }
        }
        return score;
    }
    public boolean check(String m1,String m2)
    {
        int ne= Integer.parseInt(m1, 2);
        int n2= Integer.parseInt(m2, 2);
        if(ne>n2)
        return true;

        return false;
    }
    public void change(int k,int col,int grid[][],int u,int v,boolean flag)
    {
         if(flag)
        {
            for(int d=0;d<col;d++)
            {
                if(grid[k][d]==0)
                {
                  grid[k][d]=1;
                }
                else
                {
                    grid[k][d]=0;
                }
            }
        }
        else
        {
            for(int d=0;d<col;d++)
            {
                if(grid[d][k]==0)
                {
                  grid[d][k]=1;
                }
                else
                {
                    grid[d][k]=0;
                }
            }
        }
    }
     public boolean checkCol(String m1,String m2)
    {
        int a=0,b=0;
        for(char ch: m1.toCharArray()) if(ch=='1') a++;
        for(char ch: m2.toCharArray()) if(ch=='1') b++;
        return a>b;
    }
}