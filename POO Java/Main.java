public class Main{
    public static void main(String[] args) {
        
        // Cria nova instância classe pai
        Pessoa p1 = new Pessoa("Carlos");
        // Chama método
        p1.apresentar();

        System.out.println("----------------");
        
        // Cria instância subclasse ou classe filha
        Professor prof1 = new Professor("informatica", "Carlos");
        // chama o método, porém com uma mudança na saída, exemplo de polimorfismo, @override
        prof1.apresentar();

    }
}