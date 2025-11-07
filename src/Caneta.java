public class Caneta {
    public String modelo;
    String cor;
    private float ponta;
    int carga;
    boolean tampada;

    public String getModelo(){
        return this.modelo;
    }

    public void setModelo(String m){
        this.modelo = m;
    }

    public float getPonta(){
        return this.ponta;
    }

    public void setPonta(float p){
        this.ponta = p;
    }

    void status(){
        System.out.println("Modelo: " + this.getModelo());
        //System.out.println("Uma caneta " + this.cor);
        System.out.println("Ponta: " + this.getPonta());
        //System.out.println("Carga: " + this.carga);
        //System.out.println("Está tampada? " + this.tampada);
    }

    void tampar(){
        this.tampada = true;
    }

    void rabiscar(){
        if(this.tampada == true){
            System.out.println("Erro! Não posso rabiscar.");
        } else {
            System.out.println("Estou rabiscando.");
        }
    }

    void destampar(){
        this.tampada = false;
    }
}
