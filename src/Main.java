import entities.Account;

void main() {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter account number: ");
    int accountNumber = sc.nextInt();
    System.out.print("Enter account holder: ");
    sc.nextLine();
    String accountHolder = sc.nextLine();

    Account account = new Account(accountNumber, accountHolder);

    System.out.print("Is there a initial deposit? y/n: ");
    char haveInitialDeposit = sc.next().charAt(0);

    if (haveInitialDeposit == 'y') {
        System.out.print("Enter initial deposit value: ");
        double initialDeposit = sc.nextDouble();
        account.setInitialDeposit(initialDeposit);

        System.out.println(" ");
        System.out.println("Account data: ");
        account.getAccountInformation();
        System.out.println(" ");

    } else if (haveInitialDeposit == 'n') {
        System.out.println(" ");
        System.out.println("Account data: ");
        account.getAccountInformation();
        System.out.println(" ");
    }

    System.out.print("Enter a deposit value: ");
    double deposit = sc.nextDouble();
    account.deposit(deposit);
    System.out.println("Updated Account data: ");
    account.getAccountInformation();
    System.out.println(" ");

    System.out.print("Enter a withdrawal value: ");
    double withdrawal = sc.nextDouble();
    account.withdrawal(withdrawal);
    System.out.println("Updated Account data: ");
    account.getAccountInformation();
    System.out.println(" ");


    sc.close();




}
