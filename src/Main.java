void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    System.out.println("Enter a Character");
    char input=scanner.next().charAt(0);

    switch (input)
    {
        case 'a':
            System.out.println("Vowel");
            break;
        case 'e':
            System.out.println("Vowel");
            break;
        case 'i':
            System.out.println("Vowel");
            break;
        case 'o':
            System.out.println("Vowel");
            break;
        case 'u':
            System.out.println("vowel");
            break;
        case 'A':
            System.out.println("Vowel");
            break;
        case 'E':
            System.out.println("Vowel");
            break;
        case 'I':
            System.out.println("Vowel");
            break;
        case 'O':
            System.out.println("Vowel");
            break;
        case 'U':
            System.out.println("vowel");
            break;
        default:
            System.out.println("Not a Vowel");
    }
}