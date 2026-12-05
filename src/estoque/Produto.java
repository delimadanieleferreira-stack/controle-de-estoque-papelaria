package estoque;

public class Produto { // abre a classe
	private int codigo;
	private String nome;
	private int quantidade;
	public Produto(int codigo, String nome, int quantidade) {   // abre o construtor
		
    // Atribui o código recebido ao atributo do produto   
    this.codigo = codigo;
    
    // Atribui o nome recebido ao atributo do produto
    this.nome = nome;
    
    // Atribui a quantidade recebida ao atributo do produto
    this.quantidade = quantidade;
    } // fecha o construtor
	
	// Retorna o código do produto
	public int getCodigo() {
		
		return this.codigo;
	} // fecha o método getCodigo
	
	// Altera o código do produto
	public void setCodigo(int codigo) {
		
		this.codigo = codigo;
	} // fecha o método setCodigo
	
	// Retorna o nome do produto
	public String getNome() {
		
	
		return this.nome;
	} // fecha o método getNome
	
	// Altera o nome do produto
	public void setNome(String nome) {
		
		this.nome = nome;
	} // fecha o método setNome
	
	// Retorna a quantidade do produto
	public int getQuantidade() {
		
	    return this.quantidade;
	} // fecha o método getQuantidade
	
	// Altera a quantidade do produto
	public void setQuantidade(int quantidade) {
		
	    this.quantidade = quantidade;
	} // fecha o método setQuantidade

} // fecha a classe
