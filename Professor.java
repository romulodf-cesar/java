
//PascaCase
public class Professor {
    private String nome;  
    private String escolaridade;
    //atributos : camelCase
    private String dataNascimento;
    //18-02-2005
    /*
       Contrutor é um recurso especial que é chamado 
       quando um objeto é instanciado
    */
    public Professor(){
        //IDENTAÇÃO        
    }
    /*
      O que é uma sobrecarga de construtor?
      É a possibilidade de criar mais de um construtor
      
      Para que serve a sobrecarga de construtor?
      Para que possamos instanciar objetos de diferentes formas
      
    */
    public Professor(String nome, String escolaridade, String dataNascimento){
        this.nome = nome;       
        this.escolaridade = escolaridade;
        this.dataNascimento = dataNascimento;
    }
    public Professor(String nome, String escolaridade){
        this.nome = nome;       
        this.escolaridade = escolaridade;
    }  
    public Professor(String nome){
        this.nome = nome;       
    }
    //método: camelCase 
    public String getNome(){
        return nome;
    }
  
    public String getEscolaridade(){
        return escolaridade;
    }
    //camelCase
    public String getDataNascimento(){
        return dataNascimento;
    }

   
    
}
