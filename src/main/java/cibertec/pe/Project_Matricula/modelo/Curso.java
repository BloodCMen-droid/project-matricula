package cibertec.pe.Project_Matricula.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_curso")
    private int id;

    @Column(name = "nombre_curso", nullable = false, length = 30)
    private String curso;

    @ManyToMany(mappedBy = "cursoList")
    private List<Alumno> alumnos = new ArrayList<>();

    // CONSTRUCTORES
    public Curso() {}

    public Curso(String curso) {
        this.curso = curso;
    }

    public Curso(String curso, List<Alumno> alumnos) {
        this.curso = curso;
        this.alumnos = alumnos;
    }

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public List<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
    }
}