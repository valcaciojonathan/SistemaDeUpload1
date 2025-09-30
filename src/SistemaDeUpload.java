import java.util.Scanner;
public class SistemaDeUpload {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome do arquivo para upload (ex: relatorio.pdf): ");
        String arquivo = scanner.nextLine();
        System.out.println("Onde você deseja salvar? (1 - Nuvem, 2 - Disco Local)");
        int escolha = scanner.nextInt();
        // A Variável 'servicoUpload' pode assumir a forma de qualquer
        // classe que cumpra o contrato 'Armazenavel'
        Armazenavel servoicoDeUpload = null;
        if (escolha == 1) {
            servoicoDeUpload = new UploadLocal();
        } else if (escolha == 2) {
            servoicoDeUpload = new UploadLocal();
        }
        if (servoicoDeUpload != null) {
            //*** ABSTRAÇÃO E POLIMORFISMO EM AÇÃO ***
            // O sistema principal não se importa  com os detalhes de conexão ou permissões.
            // Ele apenas confia que o objeto 'servicoDeUpload' sabe como 'salvar'.
            servoicoDeUpload.salvar(arquivo);
        } else {
            System.out.println("Serviço de upload Inválido.");
        }
        scanner.close();
    }
}
