package br.edu.fatecpg.herança.view;
import br.edu.fatecpg.herança.model.*;
import java.util.Scanner;

public class Main3{
	public static void main(String[] args) {
		SistemaDeSeguranca sistema = new SistemaDeSeguranca();
		Scanner scanner = new Scanner(System.in);
		boolean logado = false; 
		
		System.out.println("Sistema de Autenticação ");
		
		while(!logado) {
			System.out.println("Usuário: ");
			String usuario = scanner.nextLine();
			
			System.out.println("Senha: ");
			String senha = scanner.nextLine();
			
			if(sistema.login(usuario, senha)) {
				logado = true;
				System.out.println("\nLogin bem-sucedido! Bem-vindo(a)!");
			} 
			else {
				System.out.println("\nErro de login. Tente novamente.");
			}
		}
		if(sistema.isAutenticado()) {
			System.out.println("\nDeseja fazer logout? (S/N): ");
			String opcao = scanner.nextLine();
			if(opcao.equalsIgnoreCase("S")) {
				sistema.logout();
				System.out.println("Logout realizado com sucesso.");
			}
			else {
				System.out.println("Continuando na sessão...");
			}
			scanner.close();
		}
	}
}