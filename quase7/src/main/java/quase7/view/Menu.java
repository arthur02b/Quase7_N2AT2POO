package quase7.view;

import java.util.Scanner;
import quase7.controller.AlunoController;
import quase7.util.Validador;

public class Menu {

    private Scanner scanner;
    private AlunoController controller;

    public Menu() {
        this.scanner = new Scanner(System.in);
        this.controller = new AlunoController();
    }

    public void iniciar() {
        System.out.println("   Bem-vindo ao Quase7 ");
        //System.out.println("Até porque 6.9 não é 7, né?");
        System.out.println("Escolha uma opção:");
        System.out.println("1. Já cadastrado    (Login)");
        System.out.println("2. Primeiro acesso  (Cadastro)");
        System.out.print("Escolha: ");
        String opcao = scanner.nextLine();

        if (opcao.equals("1")) {
            login();
        } else if (opcao.equals("2")) {
            cadastrar();
        } else {
            System.out.println("Opção inválida!");
            iniciar();
        }
    }

    private void login() {
        System.out.print("Digite sua matrícula: ");
        String matricula = scanner.nextLine();

        if (controller.autenticar(matricula)) {
            System.out.println("\nBem-vindo, " + controller.getAluno().getNome() + "!");
            menuPrincipal();
        } else {
            System.out.println("Matrícula não encontrada!");
            iniciar();
        }
    }

    private void cadastrar() {
        System.out.print("Digite sua matrícula: ");
        String matricula = scanner.nextLine();

        if (controller.matriculaJaExiste(matricula)) {
            System.out.println("Matrícula já cadastrada! Faça login.");
            login();
            return;
        }

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        if (!Validador.textoValido(nome)) {
            System.out.println("Nome inválido!");
            cadastrar();
            return;
        }

        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();

        if (!Validador.textoValido(email)) {
            System.out.println("Email inválido!");
            cadastrar();
            return;
        }

        System.out.print("Digite seu curso: ");
        String curso = scanner.nextLine();

        if (!Validador.textoValido(curso)) {
            System.out.println("Curso inválido!");
            cadastrar();
            return;
        }

        System.out.print("Digite seu semestre (1-8): ");
        int semestre = Integer.parseInt(scanner.nextLine());

        if (!Validador.semestreValido(semestre)) {
            System.out.println("Semestre inválido! ");
            cadastrar();
            return;
        }

        controller.cadastrarAluno(nome, email, matricula, curso, semestre);
        System.out.println("\nCadastro realizado com sucesso!");
        System.out.println("Bem-vindo, " + nome + "!");
        menuPrincipal();
    }

    private void menuPrincipal() {
        System.out.println("\n- Menu Principal Quase7 -");
        System.out.println("1. Ver meus dados");
        System.out.println("2. Cadastrar disciplina");
        System.out.println("3. Ver minhas disciplinas");
        System.out.println("4. Editar disciplina");
        System.out.println("5. Excluir disciplina");
        System.out.println("6. Adicionar nota em uma disciplina");
        System.out.println("7. Ver notas de uma disciplina");
        System.out.println("8. Editar nota");
        System.out.println("9. Excluir nota");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1":
                controller.getAluno().exibirInfo();
                menuPrincipal();
                break;
            case "2":
                cadastrarDisciplina();
                break;
            case "3":
                controller.exibirDisciplinas();
                menuPrincipal();
                break;
            case "4":
                editarDisciplina();
                break;
            case "5":
                excluirDisciplina();
                break;
            case "6":
                adicionarNota();
                break;
            case "7":
                verNotas();
                break;
            case "8":
                editarNota();
                break;
            case "9":
                excluirNota();
                break;
            case "0":
                System.out.println("\nAté logo! ;)\n");
                break;
            default:
                System.out.println("Opção inválida!");
                menuPrincipal();
        }
    }

    private void cadastrarDisciplina() {
        System.out.print("Nome da disciplina: ");
        String nome = scanner.nextLine();

        if (!Validador.textoValido(nome)) {
            System.out.println("Nome inválido!");
            cadastrarDisciplina();
            return;
        }

        controller.adicionarDisciplina(nome);
        System.out.println("Disciplina cadastrada com sucesso!");
        menuPrincipal();
    }

    private void editarDisciplina() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina para editar: ");
        int indice = Integer.parseInt(scanner.nextLine());

        System.out.print("Novo nome da disciplina: ");
        String novoNome = scanner.nextLine();

        if (!Validador.textoValido(novoNome)) {
            System.out.println("Nome inválido!");
            editarDisciplina();
            return;
        }

        controller.editarDisciplina(indice, novoNome);
        System.out.println("Disciplina atualizada com sucesso!");
        menuPrincipal();
    }

    private void excluirDisciplina() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina para excluir: ");
        int indice = Integer.parseInt(scanner.nextLine());

        controller.excluirDisciplina(indice);
        System.out.println("Disciplina excluída com sucesso!");
        menuPrincipal();
    }

    private void adicionarNota() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina: ");
        int indice = Integer.parseInt(scanner.nextLine());

        System.out.print("Título: ");
        String descricao = scanner.nextLine();

        if (!Validador.textoValido(descricao)) {
            System.out.println("Descrição inválida!");
            adicionarNota();
            return;
        }

        System.out.print("Nota: ");
        double valor = Validador.parsearDouble(scanner.nextLine());

        if (!Validador.notaValida(valor)) {
            System.out.println("Nota inválida! Digite entre 0 e 10.");
            adicionarNota();
            return;
        }

        controller.adicionarNota(indice, descricao, valor);
        System.out.println("Nota adicionada com sucesso!");
        menuPrincipal();
    }

    private void verNotas() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina: ");
        int indice = Integer.parseInt(scanner.nextLine());
        controller.exibirNotas(indice);
        menuPrincipal();
    }

    private void editarNota() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina: ");
        int indiceDisciplina = Integer.parseInt(scanner.nextLine());

        controller.exibirNotas(indiceDisciplina);

        System.out.print("Escolha o número da nota para editar: ");
        int indiceNota = Integer.parseInt(scanner.nextLine());

        System.out.print("Nova descrição da nota: ");
        String novaDescricao = scanner.nextLine();

        if (!Validador.textoValido(novaDescricao)) {
            System.out.println("Descrição inválida!");
            editarNota();
            return;
        }

        System.out.print("Novo valor da nota (0 a 10): ");
        double novoValor = Validador.parsearDouble(scanner.nextLine());

        if (!Validador.notaValida(novoValor)) {
            System.out.println("Nota inválida! Digite entre 0 e 10.");
            editarNota();
            return;
        }

        controller.editarNota(indiceDisciplina, indiceNota, novaDescricao, novoValor);
        System.out.println("Nota atualizada com sucesso!");
        menuPrincipal();
    }

    private void excluirNota() {
        controller.exibirDisciplinas();

        if (controller.getAluno().getDisciplinas().isEmpty()) {
            menuPrincipal();
            return;
        }

        System.out.print("Escolha o número da disciplina: ");
        int indiceDisciplina = Integer.parseInt(scanner.nextLine());

        controller.exibirNotas(indiceDisciplina);

        System.out.print("Escolha o número da nota para excluir: ");
        int indiceNota = Integer.parseInt(scanner.nextLine());

        controller.excluirNota(indiceDisciplina, indiceNota);
        System.out.println("Nota excluída com sucesso!");
        menuPrincipal();
    }
}