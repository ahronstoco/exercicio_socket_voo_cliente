
import java.net.*;
import java.io.*;
import javax.swing.*;

public class Cliente {

    public void comunicarComServidor() {
        try {
            String comando = lerInformacaoPassagem();;
            while (!comando.trim().equalsIgnoreCase("fim")) {

                Socket socket = new Socket("localhost", 4444);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                out.println(comando);
                out.flush();

                String respostaServidor = in.readLine();
                System.out.println("Codigo:" + respostaServidor);

                if (respostaServidor != null && !respostaServidor.equalsIgnoreCase("")) {
                    int codigoResposta = Integer.parseInt(respostaServidor.trim());
                    mostrarResultado(codigoResposta);
                }
                comando = lerInformacaoPassagem();

            }
        } catch (IOException e) {
            System.out.println("Erro:" + e);
        }

        System.out.println("Fim do cliente.");
    }

    public String lerInformacaoPassagem() {
        int processo = Integer.parseInt(JOptionPane.showInputDialog("Escolha a opção: \n1 - Consulta voo \n2 - Marcação voo \n9 - Sair"));
        if (processo == 1) {
            String voo = JOptionPane.showInputDialog("Consulta:\nDigite o codigo do voo");
            String assento = JOptionPane.showInputDialog("Digite o assento:");
            return "C;" + voo + ";" + assento;
        } else {
            if (processo == 2) {
                String voo = JOptionPane.showInputDialog("Marcação:\nDigite o codigo do voo");
                String assento = JOptionPane.showInputDialog("Digite o assento:");
                return "M;" + voo + ";" + assento;
            } else {
                if (processo == 99) {
                    return "quit";
                } else {
                    return "fim";
                }
            }
        }
    }

    public void mostrarResultado(int codigo) {
        String msg;
        switch (codigo) {
            case 0:
                msg = "Voo existe e assento disponível.";
                break;
            case 1:
                msg = "Assento indisponível.";
                break;
            case 2:
                msg = "Assento inexistente.";
                break;
            case 3:
                msg = "Voo inexistente.";
                break;
            case 4:
                msg = "Marcação realizada com sucesso.";
                break;
            default:
                msg = "Código desconhecido.";
                break;
        }
    }
}
