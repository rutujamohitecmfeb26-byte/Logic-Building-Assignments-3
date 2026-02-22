import java.util.Scanner;
class AgeCategory {

   
    void checkAgeCategory() (int age) {
        this.age = age;
        if(age>50){
		System.out.print("You are a Senior Citizen");
	}else if(age<50 && age>18){
		System.out.print("You are a Adult");
	}else {
		System.out.print("You are a Minor");
	}
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter your age: ");
        int age = sc.nextInt();


        
        checkAgeCategory(age);

        
        sc.close();
    }
}