class nested_try {
    public static void main(String[] args) {
        try{
            try{
              int a=10/0;
            }
            catch(Exception e){
                System.out.println("Error inside block");
            }
            int a[]=new int [2];
            a[6]=8;
        }
        catch(Exception e)
        {
            System.out.println("Error outside block");
        }
    
    }    
}