/*
 * SISTEMA INTEGRADO DE RESERVAS DE LUGARES EM AUTOCARROS
 * SIRLA - VERSÃO 1.0
 *
 * Disciplina: Linguagem de Programação III
 * Docente: Moyo Kanivengidio
 * Grupo: 12
 * Descrição: Sistema de gestão de reservas de lugares em autocarros, com controlo de ocupação, cancelamentos e receitas.
 *
 * Programadores:
 * 1. ANTÓNIO JOAQUIM BERNARDO
 * 2. CATARINA DOMINGOS ALEXANDRE
 * 3. ELIAS JOAQUIM LOPES
 * 4. INÊS DALA MATEMBA
 * 5. TERESA LENCASTRE VUCA
 *
 * Data: 29/11/2026
 * -------------------------------------------------------------------------------------------------------------
 */

import java.util.Scanner;

public class Sirla {

    // Seção dos Métodos/Funções
    // Função responsável por apresentar o sistema
    static void apresentacao(Scanner teclado) {
        System.out.println(" ________________________________________________________________");
        System.out.println("|                 BEM-VINDO AO SISTEMA SIRLA                     |");
        System.out.println("|                              Versão 1.0                        |");
        System.out.println("|________________________________________________________________|");
        System.out.println("|                                                                |");
        System.out.println("|  O SIRLA é um sistema desenvolvido para facilitar a gestão     |");
        System.out.println("|  de reservas de lugares em autocarros permitindo visualizar    |");
        System.out.println("|  o mapa de lugares, realizar reservas individuais, em grupo,   |");
        System.out.println("|  cancelar reservas, consultar taxa de ocupação e receitas.     |");
        System.out.println("|                                                                |");
        System.out.println("|  EQUIPA DE DESENVOLVIMENTO - GRUPO 12:                         |");
        System.out.println("|                                                                |");
        System.out.println("|  1. ANTÓNIO JOAQUIM BERNARDO                                   |");
        System.out.println("|  2. CATARINA DOMINGOS ALEXANDRE                                |");
        System.out.println("|  3. ELIAS JOAQUIM LOPES                                        |");
        System.out.println("|  4. INÊS DALA MATEMBA                                          |");
        System.out.println("|  5. TERESA LENCASTRE VUCA                                      |");
        System.out.println("|________________________________________________________________|");
        System.out.print("  >> Pressione ENTER para iniciar o sistema...");
        teclado.nextLine();
    }

    // Função que mostra o menu principal
    static void menuPrincipal(){
        System.out.println(" _________________________________________________________________________________________________________________");
        System.out.println("|                                            SIRLA - MENU PRINCIPAL                                               |");
        System.out.println("| 1- Reserva Individual     | 2- Reservar Grupo           | 3- Cancelar Reserva     | 4- Ver Lugares do Autocarro |");
        System.out.println("| 5- Ver a Taxa de Ocupação | 6- Ver receita das reservas | 7- Ver tabela de preços | 0- Sair do Sistema          |");
        System.out.println("|_________________________________________________________________________________________________________________|");
        System.out.print("| Op: ");
    }

    // Função que mostra o menu de cancelar reservas
    static void menuCancelar(){
        System.out.println(" ____________________________________________________________________");
        System.out.println("|                      SIRLA - CANCELAR RESERVAS                     |");
        System.out.println("| 1- Cancelar uma Reserva  | 2- Cancelar várias Reservas | 0- Voltar |");
        System.out.println("|____________________________________________________________________|");
        System.out.print("| Op: ");
    }

    // Função que verifica se um lugar no autocarro está livre ou não
    static boolean estaLivre(int[][] carro, int linha, int coluna){
        return carro[linha][coluna] == 0;
   }

    // Função que calcula o total de lugares livres no autocarro
    static int totalLugaresLivres(int[][] carro){
        int totalLivre = 0;
        for (int i = 0; i < carro.length; i++){
            for (int j = 0; j < carro[i].length; j++){
                if (estaLivre(carro, i, j)) {
                    totalLivre++;
                }
            }
        }
        return totalLivre;
    }

    // Função que simula um autocarro e mostra os lugares livres e ocupados
    static void mapa(int[][] mapa){
        int i, j, num = 1;

        // Parte de frente
        System.out.println("    .-----------------------.");
        System.out.println("   /   ====================  \\");
        System.out.println(" _|___________________________|_");
        System.out.println("[_] +---+                     [_]");
        System.out.println("  |_+---+______   ____________|");
        for(i = 0; i < mapa.length; i++){
            System.out.print("  |"); // Corredor

            for(j = 0; j < mapa[i].length; j++){
                if (j == 2) {
                    System.out.print("  "); // Corredor
                }
                if (estaLivre(mapa, i, j)){ // Verificar se o lugar está vazio
                    System.out.printf(" %2d[ ]", num);
                }
                else{
                    System.out.printf(" %2d[X]", num);
                }
                num++;
            }
            System.out.println(" |");
        }
        // Parte de trás do autocarro
        System.out.println("  |___________________________|");
        System.out.println("   \\_________________________/");
        System.out.println();
        System.out.println("  Legenta: [ ]Livre, [X]Ocupado");
    }

    // Função responsável por reservar um lugar específico
    static void reservar(int[][] carro, Scanner teclado) {
        int lugar, linha, coluna;

        while (true) {
            System.out.println("| Digite o número do lugar que quer reservar (1-40 ou 0 para voltar): ");
            System.out.print("| R: ");
            lugar = teclado.nextInt();

            if (lugar == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (lugar < 1 || lugar > 40) {
                System.out.println("| Lugar inválido! Tente novamente.");
                continue;
            }

            // Extrair a posição do lugar a partir do número
            linha = (lugar - 1) / 4;
            coluna = (lugar - 1) % 4;

            if (!estaLivre(carro, linha, coluna)) {
                System.out.printf("| O lugar %d já está ocupado! %n", lugar);
                System.out.println("| Escolha outro lugar ou digite 0 para voltar.");
                continue;
            }
            // Ocupar o lugar
            carro[linha][coluna] = 1;
            System.out.printf("| Lugar %d reservado com sucesso! %n", lugar);
            return;
        }
    }

    // Função responsável por reservar um Grupo de lugares por meio de um intervalo
    static void reservarGrupo(int[][] carro, Scanner teclado){
        int lugarInicio, lugarFim, totalMembros;
        int linha, coluna;
        boolean grupoLivre = true;

        while (true){
            System.out.println("| Digite o número de membros (1-40 ou 0 para voltar): ");
            System.out.print("| R: ");
            totalMembros = teclado.nextInt();

            if (totalMembros == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (totalMembros >= 1 && totalMembros <= 40) {
                break;
            }
            System.out.println("| Os membros não podem ultrapassar 40! Tente novamente.");
        }

        // Verificar se existe lugares suficientes
        if (totalMembros > totalLugaresLivres(carro)) {
            System.out.println("| O autocarro não tem lugares livres suficientes para o grupo!");
            return;
        }

        while (true){
            System.out.println("| Digite o lugar inicial(1-40 ou 0 para voltar): ");
            System.out.print("| R: ");
            lugarInicio = teclado.nextInt();

            if (lugarInicio == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (lugarInicio < 1 || lugarInicio > 40) {
                System.out.println("| Lugar inválido! Tente novamente.");
                continue;
            }

            lugarFim = lugarInicio + totalMembros - 1; // Calcular o último lugar do grupo
            // Verificar se o grupo ultrapassa a capacidade
            if (lugarFim > 40) {
                System.out.printf("| Não existem lugares suficientes para o grupo a partir da posição %d! %n", lugarInicio);
                continue;
            }
            grupoLivre = true; // Reiniciar a verificação em cada tentativa

            // Verificar se todos os lugares estão livres
            for (int i = lugarInicio; i <= lugarFim; i++) {
                linha = (i-1) / 4;
                coluna = (i-1) % 4;

                if (!estaLivre(carro, linha, coluna)) {
                    grupoLivre = false;
                    break;
                }
            }

            // Se algum lugar estiver ocupado pedir outra posição
            if (!grupoLivre) {
                System.out.println("| Existe um lugar ocupado nesse intervalo!");
                System.out.println("| Escolha outro lugar inicial ou digite 0 para voltar.");
                continue;
            }

            // Se todos os lugares estiverem livres reservar o grupo
            for (int i = lugarInicio; i <= lugarFim; i++) {
                linha = (i-1) / 4;
                coluna = (i-1) % 4;
                carro[linha][coluna] = 1;
            }
            System.out.printf("| O Grupo foi reservado com sucesso! Lugares %d até %d.%n", lugarInicio, lugarFim);
            return;
        }
    }

    // Função responsável por cancelar uma reserva
    static void cancelar(int[][] carro, Scanner teclado){
        int lugar, linha, coluna;
        String confirmar;

        do {
            System.out.println("| Digite o número do lugar que quer cancelar (1-40 ou 0 para voltar): ");
            System.out.print("| R: ");
            lugar = teclado.nextInt();
            if (lugar == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (lugar < 1 || lugar > 40) {
                System.out.println("| Lugar inválido! Tente novamente.");
            }
        }while (lugar < 1 || lugar > 40);

        // Extrair a posição do lugar apartir do número
        linha = (lugar-1) / 4;
        coluna = (lugar-1) % 4;

        if (estaLivre(carro, linha, coluna)){
            System.out.printf("| O Lugar %d já se encotra Livre %n", lugar);
            return;
        }

        // Solicitar confirmação
        do {
            System.out.printf("| Deseja realmente cancelar a reserva %d? (S/N): ", lugar);

            confirmar = teclado.next();

            if (!confirmar.equalsIgnoreCase("s") && !confirmar.equalsIgnoreCase("n")) {
                System.out.println("| Resposta inválida! Digite S ou N.");
            }

        } while (!confirmar.equalsIgnoreCase("s") && !confirmar.equalsIgnoreCase("n"));

        if (confirmar.equalsIgnoreCase("n")) {
            System.out.println("| Operação cancelada!");
            return;
        }
        carro[linha][coluna] = 0;
        System.out.printf("| O lugar %d agora está livre!%n", lugar);
    }

    // Função responsável por cancelar um intervalo de reservas
    static void cancelarIntervalo(int[][] carro, Scanner teclado) {
        int lugarInicio, lugarFim, linha, coluna;
        int lugaresCancelados = 0;
        String confirmar;

        do {
            System.out.print("| Digite o primeiro lugar (1-40 ou 0 para voltar): ");
            lugarInicio = teclado.nextInt();

            if (lugarInicio == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (lugarInicio < 1 || lugarInicio > 40) {
                System.out.println("| Lugar inválido! Tente novamente.");
            }

        } while (lugarInicio < 1 || lugarInicio > 40);

        do {
            System.out.print("| Digite o último lugar (1-40 ou 0 para voltar): ");
            lugarFim = teclado.nextInt();

            if (lugarFim == 0) {
                System.out.println("| Operação cancelada!");
                return;
            }
            if (lugarFim < lugarInicio || lugarFim > 40) {
                System.out.println("| Intervalo inválido! Tente novamente.");
            }

        } while (lugarFim < lugarInicio || lugarFim > 40);

        // Solicitar confirmação
        do {
            System.out.printf("| Desejas realmente cancelar os lugares %d até %d? (S/N): ", lugarInicio, lugarFim);

            confirmar = teclado.next();

            if (!confirmar.equalsIgnoreCase("s") && !confirmar.equalsIgnoreCase("n")) {
                System.out.println("| Resposta inválida! Digite S ou N.");
            }
        } while (!confirmar.equalsIgnoreCase("s") && !confirmar.equalsIgnoreCase("n"));

        if (confirmar.equalsIgnoreCase("n")) {
            System.out.println("| Operação cancelada!");
            return;
        }

        // Percorrer o intervalo e liberar os lugares ocupados
        for (int i = lugarInicio; i <= lugarFim; i++) {

            linha = (i-1) / 4;
            coluna = (i-1) % 4;

            if (!estaLivre(carro, linha, coluna)) {
                carro[linha][coluna] = 0;
                lugaresCancelados++;
            }
        }
        if (lugaresCancelados > 0) {
            System.out.printf("| %d lugar(es) foram liberados com sucesso!%n", lugaresCancelados);
        } else {
            System.out.println("| Não existem lugares ocupados neste intervalo.");
        }
    }

    // Função responsável por calcular e mostrar a Taxa de ocupação do autocarro
    static void taxaOcupacao(int[][] carro){
        int lugaresLivres, lugaresOcupados;
        double percentagem;

        lugaresLivres = totalLugaresLivres(carro);
        lugaresOcupados = 40 - lugaresLivres;
        percentagem = lugaresOcupados * 100.0 / 40;

        System.out.printf("| O autocarro está %.2f%% ocupado.%n", percentagem);
        System.out.printf("| Lugares ocupados: %d %n", lugaresOcupados);
        System.out.printf("| Lugares livres: %d %n", lugaresLivres);

        if (percentagem >= 90) {
            System.out.println("| ATENÇÃO: A ocupação atingiu 90%!");
            System.out.println("| Recomenda-se encerrar as vendas.");
        }
    }

    // Função responsável por calcular o total do valor arrecadado em todos os lugares reservados
    static void receitaReserva(int[][] carro){
            int receita = 0;
            int preco;

            for (int i = 0; i < carro.length; i++) {
                // Identificar o preço de acordo com a fila
                if (i == 0) {
                    preco = 10000;
                }
                else if (i <= 3) {
                    preco = 9000;
                }
                else if (i <= 6) {
                    preco = 8000;
                }
                else {
                    preco = 7000;
                }

                // Percorrer os lugares da fila
                for (int j = 0; j < carro[i].length; j++) {
                    if (carro[i][j] == 1) {
                        receita += preco;
                    }
                }
            }
            System.out.printf("| O Valor estimado das reservas é: %d Kz.%n", receita);
        }

    // Função responsável por mostar a tabela de preços por fila
    static void tabelaPreco() {
        System.out.println(" ========== TABELA DE PREÇOS ===========");
        System.out.println("| Fila 1       - VIP        : 10.000 Kz |");
        System.out.println("| Filas 2 à 4  - Normal     : 9.000 Kz  |");
        System.out.println("| Filas 5 à 7  - Economica1 : 8.000 Kz  |");
        System.out.println("| Filas 8 à 10 - Economica2 : 7.000 Kz  |");
        System.out.println(" =======================================");
    }


    // Nosso método Principal
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in); // Leitura pelo Teclado

        // Seção das variaveis
        int[][] autoCarro = new int[10][4];
        int op, subOp;

        apresentacao(teclado);

        do {
            menuPrincipal();
            op = teclado.nextInt();
            switch (op){
                case 1:
                    reservar(autoCarro, teclado);
                    break;
                case 2:
                    reservarGrupo(autoCarro, teclado);
                    break;
                case 3:
                    do {
                        menuCancelar();
                        subOp = teclado.nextInt();

                        switch (subOp) {
                            case 1:
                                cancelar(autoCarro, teclado);
                                break;
                            case 2:
                                cancelarIntervalo(autoCarro, teclado);
                                break;
                            case 0:
                                System.out.println("| A voltar ao menu principal...");
                                break;
                            default:
                                System.out.println("| Opção inválida! Tente novamente.");
                                break;
                        }
                    } while (subOp != 0);

                    break;
                case 4:
                    mapa(autoCarro);
                    break;
                case 5:
                    taxaOcupacao(autoCarro);
                    break;
                case 6:
                    receitaReserva(autoCarro);
                    break;
                case 7:
                    tabelaPreco();
                    break;
                case 0:
                    System.out.println("| Até Breve.");
                    break;
                default:
                    System.out.println("| Opção Inválida. Tente novamente");
                    break;
            }
        }while (op != 0);
    }
}
