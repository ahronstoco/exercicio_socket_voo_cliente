public class Principal {

    public static void main(String[] args) {
        try {
            Cliente cliente = new Cliente();
            cliente.comunicarComServidor();
        } catch (Exception e) {
            System.out.println("Erro:" + e);
        }
    }
}