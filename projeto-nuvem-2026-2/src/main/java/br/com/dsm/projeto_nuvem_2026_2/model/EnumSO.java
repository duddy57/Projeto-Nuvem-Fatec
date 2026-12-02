package br.com.dsm.projeto_nuvem_2026_2.model;

public enum EnumSO {
	
	CENT_OS("CentOS"), ROCKY_LINUX("Rocky Linux"), 
	MAC_OS("Mac OS"), ANDROID("Android"), 
	WINDOWS_XP("Windows XP"), 
	WINDOWS_SERVER("Windows Server"),
	UBUNTU("Ubuntu");
	
	private String descricao;
	
	private EnumSO(String descricao) {
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return this.descricao;
	}

}
