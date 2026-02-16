import java.util.Scanner;
class RootsandSquare{

	public static void SqareRoot(int n){
		int low = 1, high = n;
		double res = 1;
		if(n == 0){
			System.out.println("Number should be greater than 1.");
		}else{
			while(low <= high){
				double mid = low + (high - low)/2;

				if(mid*mid <= n){
					res = mid;
					low = mid + 1;
				}else{
					high = mid - 1;
				}
			}

			System.out.println("Sqare Root of "+n+" is: "+ res);
		}
	}

	public static void CubeRoot(int n){
		int low = 1, high = n;
		double res = 1;
		if(n == 0){
			System.out.println("Number should be greater than 1.");
		}else{
			while(low <= high){
				double mid = low + (high - low)/2;

				if(mid*mid*mid <= n){
					res = mid;
					low = mid + 1;
				}else{
					high = mid - 1;
				}
			}

			System.out.println("Cube Root of "+n+" is: "+ res);
		}
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int n = sc.nextInt();

		System.out.println("Sqare of the number: "+n*n);
		System.out.println("Square root of the number: "+SqareRoot(n));
		System.out.println("Cube of the number: "+n*n*n);
		System.out.println("Cube root of the number: "+CubeRoot(n));
	}
}