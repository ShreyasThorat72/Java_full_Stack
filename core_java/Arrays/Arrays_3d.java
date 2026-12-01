class Arrays_3d
{
    public static void main(String[] args) {
        
        int arr[][][]={{ {2,3,8},{4,6,7},{5,6,5}},
                    
                      { {2,4,6},{5,6,7},{7,8,9}}
                     
        };

        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
             for(int k=0;k<arr[i][j].length;k++)
             {
                System.out.println(arr[i][j][k]);
             }
            }
        }
    }
}