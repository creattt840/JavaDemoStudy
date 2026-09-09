package hot100;

public class test41 {
    public int numIslands(char[][] grid) {
        //如果二维数组为空则直接返回0
        if (grid==null||grid.length==0){
            return 0;
        }

        //拿到行数和列数
        int hs= grid.length;
        int ls= grid[0].length;
        //定义一个整数计算岛屿数量
        int islands=0;

        //然后遍历每一个元素
        for (int i = 0; i < hs; i++) {
            for (int j = 0; j < ls; j++) {
                //如果遇到1则进行递归，直到完全返回，此时岛屿数量加一
                if (grid[i][j]=='1'){
                    islands++;
                    dfs(grid,i,j);
                }
            }
        }
        //返回岛屿数量
        return islands;
    }

    public void dfs(char[][] grid,int h,int l){
        //拿到行数和列数
        int hs= grid.length;
        int ls= grid[0].length;
        //判断特殊情况
        //如果是二位数组外直接返回
        //如果当前遇到水（0）的部分，直接返回
        if (h>=hs || l>=ls || h<0 || l<0 || grid[h][l]=='0'){
            return;
        }

        //如果当前位置还是1则证明还在岛屿中，当前位置变为0防止再次遍历到
        grid[h][l]='0';

        //分别递归当前1部分的上下左右
        dfs(grid,h-1,l);
        dfs(grid,h,l-1);
        dfs(grid,h+1,l);
        dfs(grid,h,l+1);
    }
}
