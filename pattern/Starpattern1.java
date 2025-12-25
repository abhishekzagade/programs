 //lines->outer loop
 //number of times item will print->inner loop
 //what to print(*,character,number)

  class Starpattern1{
    public static void main(String args[]){
        for(int line=1;line<=4;line++){
            for(int star=1;star<=line;star++){
                System.out.print("*"); 
            }
            System.out.println(); 
        }
    }
  }