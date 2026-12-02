package br.com.dsm.projeto_nuvem_2026_2.model;

public enum EnumStatus {
	
	ATIVA("Ativa"), DESATIVADA("Desativada"),
	SUSPENSA("Suspensa"), EM_MANUTENCAO("Em Manutenção");
	
	private String descricao;
	
	private EnumStatus(String descricao) {
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return this.descricao;
	}
	

}
