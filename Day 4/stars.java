class stars{
    public static void main(String[] args) {
        int c = 5 ;
        
        for(int i = 1; i <= c; i++){
            for(int j = 1; j <= i; j++){ 
                System.out.print("*");
            }
            System.out.println();  
        }
        
        System.out.println(); 
        
        for(int j = c; j >= 1; j--){
           for(int i = 1; i <= j; i++) { 
                System.out.print("*");
            }
            System.out.println();
        } 
    }
}