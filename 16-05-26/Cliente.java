package cadastro.model;

/**
 * Entidade Cliente - Diagrama de Classe UML
 *
 * Atributos (privados):
 *   - id        : int
 *   - nome      : String
 *   - email     : String
 *   - telefone  : String
 *   - cpf       : String
 *   - endereco  : String
 *   - cidade    : String
 *   - uf        : String
 *
 * Métodos (públicos): getters, setters, toString
 */
public class Cliente {

    private int    id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    private String endereco;
    private String cidade;
    private String uf;

    // ---- Construtores ----

    public Cliente() {}

    public Cliente(String nome, String email, String telefone,
                   String cpf, String endereco, String cidade, String uf) {
        this.nome     = nome;
        this.email    = email;
        this.telefone = telefone;
        this.cpf      = cpf;
        this.endereco = endereco;
        this.cidade   = cidade;
        this.uf       = uf;
    }

    // ---- Getters e Setters ----

    public int    getId()       { return id; }
    public void   setId(int id) { this.id = id; }

    public String getNome()            { return nome; }
    public void   setNome(String nome) { this.nome = nome; }

    public String getEmail()              { return email; }
    public void   setEmail(String email) { this.email = email; }

    public String getTelefone()                  { return telefone; }
    public void   setTelefone(String telefone)   { this.telefone = telefone; }

    public String getCpf()            { return cpf; }
    public void   setCpf(String cpf)  { this.cpf = cpf; }

    public String getEndereco()                  { return endereco; }
    public void   setEndereco(String endereco)   { this.endereco = endereco; }

    public String getCidade()                { return cidade; }
    public void   setCidade(String cidade)   { this.cidade = cidade; }

    public String getUf()           { return uf; }
    public void   setUf(String uf)  { this.uf = uf; }

    @Override
    public String toString() {
        return String.format("[%d] %-30s | CPF: %s | %s | %s/%s",
            id, nome, cpf, email, cidade, uf);
    }
}
