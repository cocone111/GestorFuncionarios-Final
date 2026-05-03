package modelo;

public class Funcionario {
    private int idFuncionario;
    private String documento;
    private String nombres;
    private String apellidos;
    private int idDepartamento;
    private double salario;

    // Constructor vacío
    public Funcionario() {}

    // Constructor con parámetros
    public Funcionario(String documento, String nombres, String apellidos, int idDepartamento, double salario) {
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.idDepartamento = idDepartamento;
        this.salario = salario;
    }

    // Getters y Setters
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public int getIdDepartamento() { return idDepartamento; }
    public void setIdDepartamento(int idDepartamento) { this.idDepartamento = idDepartamento; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}