
public class Curso {
    
    //Atributos

    private int id;
    private String nome;
    private String sigla;
    private String periodo;
    private String observacoes;

    //Propriedades

    public void setId(int id){
        
        if (id < 0 ){
            System.out.println("Código invalido, coloque um número maior que zero");
            System.exit(id);
        } else {
        this.id = id; } 
    }
    public int getId(){
        return id;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return nome;
    }

    public void setSigla(String sigla){
        this.sigla = sigla;
    }
    public String getSigla(){
        return sigla;
    }

    public void setPeriodo(String periodo){
        this.periodo = periodo;
    }
    public String getPeriodo(){
        return periodo;
    }

    public void setObservacoes(String observacoes){

       
        if (observacoes == null){
            System.out.println("As informações não podem ser nulas!");
            
        } else if(observacoes.matches(".*\\d.*")) {
        
            System.out.println("As observações não podem conter números");
            } else {
        this.observacoes = observacoes; } 
    }
    public String getObservacoes(){
        return observacoes;
    }

}