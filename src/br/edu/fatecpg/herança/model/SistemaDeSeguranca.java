package br.edu.fatecpg.herança.model;

public class SistemaDeSeguranca implements Autenticavel{
	private static final String LOGIN_CORRETO = "admin";
	private static final String SENHA_CORRETA = "1234";
	private boolean autenticado;
	
	public SistemaDeSeguranca() {
		this.autenticado = false;
	}
	
	@Override
	public boolean login(String usuario, String senha) {
		if(usuario.equals(LOGIN_CORRETO)&& senha.equals(SENHA_CORRETA)) {
			this.autenticado = true;
			return true;
		}else {
			this.autenticado = false; 
			return false; 
		}
		
	}
	@Override
	public void logout() {
		this.autenticado = false;
		
	} 
	
	public boolean isAutenticado() {
		return autenticado; 
	}
}