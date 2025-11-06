public class Agenda {
    public static void main(String args){
      contato c1 = new 
    contato("Ana","99999-1234",
    "ana@gmail.com");
       contato c2 =  new 
    contato ("Carlos", "98888-4321",
    "carlos@hotmail.com");

       System.out.println("Contatos da agenda:");
        c1.mostrarContato();
        c2.mostrarContato();
    }

}

 class Contato{
    String nome;
    String telefone;
    String email;

    Contato(String nome,String 
    telefone,String email){
        this.nome = ;
        this.telefone = ;
        this.email = ;
    }
    
    void mostrarConato(){
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);

    System.out.println("------------------");
    
    }
 }