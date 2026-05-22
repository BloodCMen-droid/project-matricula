package cibertec.pe.Project_Matricula.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_alumno")
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_alumno")
    private int codigo;

    @Column(name = "nombre_alumno", nullable = false, length = 20)
    private String nombre;

    @Column(name = "apellido_alumno", nullable = false, length = 20)
    private String apellido;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "tbl_alumno_curso",
        joinColumns = @JoinColumn(name = "cod_alumno"),
        inverseJoinColumns = @JoinColumn(name = "cod_curso")
    )
    private List<Curso> cursoList = new ArrayList<>();

    // CONSTRUCTORES
    public Alumno() {}

    public Alumno(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Alumno(String nombre, String apellido, List<Curso> cursoList) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cursoList = cursoList;
    }

    // GETTERS Y SETTERS
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public List<Curso> getCursoList() {
        return cursoList;
    }

    public void setCursoList(List<Curso> cursoList) {
        this.cursoList = cursoList;
    }
}