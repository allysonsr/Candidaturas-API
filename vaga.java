public class vaga {

    public record vaga(String empresa, String cargo, String status) {}

    public static void main(String[] args){

        Vaga vaga = new Vaga("Sankya", "Analista de suporte jr", "APLICADO");
        
        System.out.println(vaga.empresa()); //Saída Sankya
        System.out.println(vaga);           //Saída [empresa=Sankya, cargo=Analista de suporto Jr", "status=APLICADO"]
    }
}