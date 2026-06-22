public class MergeTwoSortedArrays{
 public static void main(String []args){
   int a[]={1,3,5,6,7};
   int b[]={2,4,8,9};

   int c[]= new int[a.length+b.length];
  for(int ele : c){
     System.out.print(ele+" ");
   }

   merge(c,a,b);
  
   for(int ele : c){
     System.out.print(ele+" ");
   }
  }
public static void merge(int c[],int a[],int b[]){
  int i=0,j=0,k=0;
while(i<a.length && j<b.length){
  if(a[i]<b[j]){
   c[k]=a[i];
   i++;
   k++;
   }
  else{
  c[k]=b[j];
  j++;
  k++;
   }
  }
while(i<a.length){
c[k]=a[i];
i++;
k++;
}
while(i<b.length){
c[k]=b[j];
j++;
k++;
}
 }
}