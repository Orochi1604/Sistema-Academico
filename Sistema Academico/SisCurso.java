import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class SisCurso {
    List<Curso> cursos = new ArrayList<>();
    Scanner teclado = new Scanner(System.in);
    int opcao = 0;

    public SisCurso(){
        this.exibir();
    }

    private void exibir(){
        do {
            System.out.println("Menu De Cursos");
            System.out.println("11- Adicionar Novo Curso");
            System.out.println("12- Adicionar disciplinas ao curso");
            System.out.println("13- Pesquisar Cursos Pelo ID");
            System.out.println("14- Remover Curso");
            System.out.println("15- Listar Cursos");
            System.out.println("19- Sair");
            opcao = teclado.nextInt();

            switch(opcao){

                case 11:
                adicionarCurso();

                break;
                case 12:
                adcionarDisciplina();

                break;
                case 13:
                pesquisarCursoPorId();

                break;

                case 14:
                removerCurso();
                break;

                case 15:
                listarCurso();
                break;

            }

        } while (opcao != 19);

    }
    private void adicionarCurso(){
        Curso curso = new Curso();
                System.out.println("Digite o ID do curso: ");
                curso.setId(teclado.nextInt());
                 teclado.nextLine();
                System.out.println("Digite o Nome do curso: ");
                curso.setNome(teclado.nextLine());
                System.out.println("Digite uma Sigla para o curso: ");
                curso.setSigla(teclado.next());
                System.out.println("Digite um Período para o curso: ");
                curso.setPeriodo(teclado.next());
                System.out.println("Digite uma Observação para o curso: ");
                curso.setObservacoes(teclado.next());
                cursos.add(curso);
                System.out.println("Curso Adicionado com Sucesso!");
    }
    private void pesquisarCursoPorId() {
        System.out.println("Digite o ID para pesquisar: ");
        int id = teclado.nextInt();
        for (Curso a : cursos) {
            if (a.getId() == id) {
                System.out.println("Curso encontrado: " + a.getNome());
                return;
            }
        }
    }

    private void listarCurso(){

        System.out.println("Lista de Cursos: ");
        for (Curso a: cursos ) {
        System.out.println("ID: " + a.getId() +  " Nome: " + a.getNome() + " Sigla: " + a.getSigla() + 
        " Período: " + a.getPeriodo() + " Observações: " + a.getObservacoes());
                }

    }

    private void adcionarDisciplina(){
    if (cursos.isEmpty()) {
        System.out.println("Nenhum curso cadastrado! Cadastre um curso primeiro.");
        return;
    }
    
    
    System.out.println("Cursos disponíveis:");
    for (Curso curso : cursos) {
        System.out.println("ID: " + curso.getId() + " - " + curso.getNome());
    }
    
    System.out.println("Digite o ID do curso para adicionar disciplinas:");
    int idCurso = teclado.nextInt();
    teclado.nextLine(); // Limpar buffer
    
  
    Curso cursoSelecionado = null;
    for (Curso curso : cursos) {
        if (curso.getId() == idCurso) {
            cursoSelecionado = curso;
            break;
        }
    }
    
    if (cursoSelecionado == null) {
        System.out.println("Curso não encontrado!");
        return;
    }
    

    SisDisciplinas sisDisciplina = new SisDisciplinas();
    sisDisciplina.exibir();
}

    private void removerCurso(){
        Curso localizado = null;
        int codigo;

        System.out.println("Insira o código");
        codigo = teclado.nextInt();

        for (Curso item : cursos) {
        if (item.getId() == codigo){
            localizado = item;
            break;
        }
    }
    
   
    if (localizado != null) {
        cursos.remove(localizado);
        System.out.println("Curso removido");
    } else {
        System.out.println("Curso não encontrado!");
    }

    }
    }
