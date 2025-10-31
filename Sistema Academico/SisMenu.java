import java.util.Scanner;
public class SisMenu {
    Scanner teclado = new Scanner(System.in);
    int opcao = 0;


    public void exibir(){
        do{

        System.out.println("1- Menu de cursos");
        System.out.println("2- Cadastro de Alunos");
        System.out.println("9- Sair");

        opcao = teclado.nextInt();

        switch (opcao){

            case 1:
            SisCurso menSisCurso = new SisCurso();
            menSisCurso.toString();

            break;
            case 2:
            
            break;

        }
        } while (opcao != 9);
    }
}
