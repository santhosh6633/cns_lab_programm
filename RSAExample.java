import java.math.BigInteger;
import java.util.Scanner;

public class RSAExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Choose two prime numbers
        System.out.print("Enter prime number p: ");
        BigInteger p = sc.nextBigInteger();

        System.out.print("Enter prime number q: ");
        BigInteger q = sc.nextBigInteger();

        // Step 2: Compute n = p * q
        BigInteger n = p.multiply(q);

        // Step 3: Compute phi(n)
        BigInteger phi = (p.subtract(BigInteger.ONE))
                .multiply(q.subtract(BigInteger.ONE));

        // Step 4: Choose e
        System.out.print("Enter public key e: ");
        BigInteger e = sc.nextBigInteger();

        // Step 5: Compute d
        BigInteger d = e.modInverse(phi);

        System.out.println("\nPublic Key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private Key (d, n): (" + d + ", " + n + ")");

        // Step 6: Encryption
        System.out.print("\nEnter message (number): ");
        BigInteger message = sc.nextBigInteger();

        BigInteger cipher = message.modPow(e, n);
        System.out.println("Encrypted message: " + cipher);

        // Step 7: Decryption
        BigInteger decrypted = cipher.modPow(d, n);
        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }
}