package com.itheima.hello;

public class sb {

        public static void main(String[] args) {

            int[] scores={79,52,98,81};
            /********** Begin **********/
            //调用方法，传入成绩数组，并获取成绩的个数
            int count= sort(scores);
            /********** End **********/
            System.out.println("共有"+count+"个成绩信息！");
        }

        /*
         * 功能：将考试成绩排序并输出，返回成绩的个数
         *
         */
        /********** Begin **********/
        public static int sort(   int []a    ){
            // 数组从小到大排序处理
            int n=a.length;
            for(int i=0;i<n-1;i++)
            {
                int MinIndex=i;
                for(int j=i+1;j<n;j++)
                {
                    if(a[j]<a[MinIndex])
                    {
                        MinIndex=j;
                    }
                }
                if(i!=MinIndex)
                {
                    int t=a[i];
                    a[i]=a[MinIndex];
                    a[MinIndex]=t;
                }
            }


            // 打印出数组
            for(int i=0;i<n;i++)
            {
                System.out.print(a[i]+" ");
            }


            //返回数组中元素的个数
            return  n;

        }

}
