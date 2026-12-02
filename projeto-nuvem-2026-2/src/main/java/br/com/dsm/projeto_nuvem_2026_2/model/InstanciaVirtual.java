package br.com.dsm.projeto_nuvem_2026_2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "instancia_virtual")
public class InstanciaVirtual {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private Integer qtdCPU;
	private Double totalDisco;
	private Double qtdMemRAM;
	private Double custoHora;
	@Enumerated(EnumType.STRING)
	private EnumStatus status;
	@Enumerated(EnumType.STRING)
	private EnumSO sistemaOperacional;
	private Integer qtdAtualRequisicoes;

	public InstanciaVirtual() {

	}

	public InstanciaVirtual(Long id, String nome, Integer qtdCPU, Double totalDisco, Double qtdMemRAM, Double custoHora,
			EnumStatus status, EnumSO sistemaOperacional, Integer qtdAtualRequisicoes) {
		super();
		this.id = id;
		this.nome = nome;
		this.qtdCPU = qtdCPU;
		this.totalDisco = totalDisco;
		this.qtdMemRAM = qtdMemRAM;
		this.custoHora = custoHora;
		this.status = status;
		this.sistemaOperacional = sistemaOperacional;
		this.qtdAtualRequisicoes = qtdAtualRequisicoes;
	}

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getQtdCPU() {
		return qtdCPU;
	}

	public void setQtdCPU(Integer qtdCPU) {
		this.qtdCPU = qtdCPU;
	}

	public Double getTotalDisco() {
		return totalDisco;
	}

	public void setTotalDisco(Double totalDisco) {
		this.totalDisco = totalDisco;
	}

	public Double getQtdMemRAM() {
		return qtdMemRAM;
	}

	public void setQtdMemRAM(Double qtdMemRAM) {
		this.qtdMemRAM = qtdMemRAM;
	}

	public Double getCustoHora() {
		return custoHora;
	}

	public void setCustoHora(Double custoHora) {
		this.custoHora = custoHora;
	}

	public EnumStatus getStatus() {
		return status;
	}

	public void setStatus(EnumStatus status) {
		this.status = status;
	}

	public EnumSO getSistemaOperacional() {
		return sistemaOperacional;
	}

	public void setSistemaOperacional(EnumSO sistemaOperacional) {
		this.sistemaOperacional = sistemaOperacional;
	}

	public Integer getQtdAtualRequisicoes() {
		return qtdAtualRequisicoes;
	}

	public void setQtdAtualRequisicoes(Integer qtdAtualRequisicoes) {
		this.qtdAtualRequisicoes = qtdAtualRequisicoes;
	}

}
