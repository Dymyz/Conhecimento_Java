import objects.auth.User;

import java.util.Scanner;
import java.util.ArrayList;
public class Main {

    public static void main(String[] args) {
        boolean loop = true;
        ArrayList<User> usersList = new ArrayList<>();

        Scanner scanf = new Scanner(System.in);
        System.out.println("Seja Bem vindo ao banco de dados");
        do {

            int opt = writeMenu(scanf);
            scanf.nextLine();
            switch (opt) {
                case 0:
                    loop=false;
                    break;
                case 1:
                    System.out.println("Informe o seu email");
                    String email = scanf.nextLine();
                    System.out.println("Informe uma senha ");
                    String password = scanf.nextLine();
                    System.out.println("repita a senha");
                    String repeatPassword = scanf.nextLine();
                    while (!password.equals(repeatPassword)) {
                        System.out.println("as senhas estão diferentes, digite novamente");
                        System.out.println("Informe uma senha ");
                        password = scanf.nextLine();
                        System.out.println("repita a senha");
                        repeatPassword = scanf.nextLine();
                    }
                    User user= new User(email, password);
                    usersList.add(user);
                    break;
                case 2:
                    System.out.println("Informe o email");
                    String emailLogin = scanf.nextLine();

                    System.out.println("Informe a senha");
                    String passwordLogin = scanf.nextLine();

                    boolean autenticado = false;

                    for (int i = 0; i < usersList.size(); i++) {
                        User aux = usersList.get(i);
                        if (aux.getUsername().equals(emailLogin)) {
                            if (aux.checkPassword(passwordLogin)){
                                autenticado = true;
                                break;
                            }
                        }
                    }

                    if (autenticado) {
                        System.out.println("Login bem-sucedido!");

                    } else {
                        System.out.println("Email ou senha incorretos.");
                    }
                    break;
                }
        }
        while (loop);
    }

    public static int writeMenu(Scanner scanf){
        System.out.println("Escolha uma opção:");
        System.out.println("1-Cadastrar");
        System.out.println("2-Logar");
        System.out.println("0-Sair");
        return scanf.nextInt();

    }

}