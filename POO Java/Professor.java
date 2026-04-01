public class Professor extends Pessoa {
    String area;

    public Professor(String area, String nome){
        super(nome);
        this.area = area;   
    }

    @Override
    public void apresentar(){
        System.out.println("Ola eu sou: " + this.nome + " e eu trabalho na área: " + this.area);
    }
}