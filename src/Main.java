
public class Main{
    public static void main(String[] args){
        ContaBanco pessoa1 = new ContaBanco();
        pessoa1.setNumConta(1111);
        pessoa1.setDono("Julius");
        pessoa1.abrirConta("CC");

        ContaBanco pessoa2 = new ContaBanco();
        pessoa2.setNumConta(2222);
        pessoa2.setDono("Marias");
        pessoa2.abrirConta("CP");

        pessoa1.depositar(100f);
        pessoa2.depositar(500f);
        pessoa2.sacar(1000);

        pessoa1.estadoAtual();
        pessoa2.estadoAtual();
    }
}
