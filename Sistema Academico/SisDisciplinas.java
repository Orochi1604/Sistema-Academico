import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class SisDisciplinas {

    List<Disciplina> disciplinas = new ArrayList<>();
    Scanner teclado =  new Scanner(System.in);
    int opcao = 0;

    public void exibir(){

        do{
        System.out.println("21- Adicionar Disciplinas ");
        System.out.println("22- Pesquisar Disciplinas Pelo ID");
        System.out.println("23- Excluir Disciplinas");
        System.out.println("24- Listar Disciplinas Do Curso");
        System.out.println("29- Sair");
        opcao = teclado.nextInt();
        teclado.nextLine();

            switch (opcao) {
                case 21:
                adicionarDisciplina();
                    break;
                case 22:
                
                    break;
                case 23:

                    break;
                case 24:

                    break;
            }

        } while (opcao != 29);
       
    }

    private void adicionarDisciplina(){
        Disciplina disciplina = new Disciplina();
        System.out.println("Informe o ID da discplina: ");
        disciplina.setId(teclado.nextInt());
        teclado.nextLine();
        System.out.println("Informe o nome da Disciplina");
        disciplina.setNome(teclado.nextLine());
        System.out.println("Informe a carga horária: ");
        disciplina.setCargah(teclado.nextInt());
        System.out.println("Informe as observações da disciplina: ");
        disciplina.setObs(teclado.nextLine());
        System.out.println("Disciplina cadastrada com sucesso!");

        disciplinas.add(disciplina);
        
    }
  
    }

