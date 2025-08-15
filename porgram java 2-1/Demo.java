class Demo{
public static void main(String[] args){
int a[]={4,3,5,9,2};
int temp=0;
for(int i=0;i<a.length;i++,j++){
if (a(a[i]>a[j])){
temp=a[i];
a[i]=a[j];
a[j]=temp;
}}
for(int k=0;k<a.length-1;k++){
System.out.println(a[k]);
}}}