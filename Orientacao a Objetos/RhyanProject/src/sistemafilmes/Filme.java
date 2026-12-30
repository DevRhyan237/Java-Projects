package sistemafilmes;

public class Filme {
	private String titulo;
	private int duracao;
	private Double precoLocacao;
	private Double valorAtraso = 2.00;
	private int diaLocacao;
	private int diaDevolucao;
	private int diaPrevistoDevolucao;
	private Cliente cliente;
	private Boolean isDisponivel = true;
	private Double multa;
	double valorTotal = 0.0;
	
	public Filme(String titulo, int duracao, Double precoLocacao) {
		this.titulo = titulo;
		this.duracao = duracao;
		this.precoLocacao = precoLocacao;
	}
	
	public void locarFilme(int diaLocacao, Cliente cliente) {
		this.cliente = cliente;
		this.diaLocacao = diaLocacao;
		if(isDisponivel) {
			setIsDisponivel(false);
		}
		try {
			System.out.println("Filme" + this.titulo + "alocado com sucesso!");
		}catch(Exception e) {
			System.out.println("Filme não encontrado!");
		}
	}
	public Double devolverFilme(Double valorAtraso, int diaDevolucao, int diaPrevistoDevolucao) {
		setDiaDevolucao(diaDevolucao);
		setDiaPrevistoDevolucao(diaPrevistoDevolucao);
		if(diaDevolucao > diaPrevistoDevolucao) {
			this.valorTotal = this.precoLocacao + calcularMulta();
		}else {
			this.valorTotal = this.precoLocacao;
		}
		return valorTotal;
		
	}
	
	private Double calcularMulta() {
		this.multa = valorAtraso * (this.diaDevolucao - this.diaPrevistoDevolucao);
		return multa;
	}
	
	public int getDiaPrevistoDevolucao() {
		return diaPrevistoDevolucao;
	}

	public void setDiaPrevistoDevolucao(int diaPrevistoDevolucao) {
		this.diaPrevistoDevolucao = diaPrevistoDevolucao;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public Double getPrecoLocacao() {
		return precoLocacao;
	}

	public void setPrecoLocacao(Double precoLocacao) {
		this.precoLocacao = precoLocacao;
	}

	public int getDiaLocacao() {
		return diaLocacao;
	}

	public void setDiaLocacao(int diaLocacao) {
		this.diaLocacao = diaLocacao;
	}

	public int getDiaDevolucao() {
		return diaDevolucao;
	}

	public void setDiaDevolucao(int diaDevolucao) {
		this.diaDevolucao = diaDevolucao;
	}

	public Boolean getIsDisponivel() {
		return isDisponivel;
	}

	public void setIsDisponivel(Boolean isDisponivel) {
		this.isDisponivel = isDisponivel;
	}
}
