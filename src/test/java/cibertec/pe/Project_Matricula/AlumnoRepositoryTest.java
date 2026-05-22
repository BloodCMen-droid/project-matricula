package cibertec.pe.Project_Matricula;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.*;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.*;
import org.springframework.test.annotation.*;

import cibertec.pe.Project_Matricula.modelo.Alumno;
import cibertec.pe.Project_Matricula.modelo.Curso;
import cibertec.pe.Project_Matricula.repository.IAlumnoRepository;
import cibertec.pe.Project_Matricula.repository.ICursoRepository;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
public class AlumnoRepositoryTest {
    
	@Autowired
	private IAlumnoRepository alu;
	
	@Autowired
	private ICursoRepository cur;

	
	@Test
	@Rollback(false)
  public void saveAlumno() {
		Alumno alumno = new Alumno("Pancracios" , "Sandalios");
		alu.save(alumno);
	}
	

	@Test
	@Rollback(false)
	public void saveAlumno_Curso() {
		Curso curso = new Curso("Java");
		cur.save(curso);
		
		Curso curso2 = new Curso("C#");
		cur.save(curso2);
		
		List<Curso> ListaCurso  = new ArrayList();
		ListaCurso.add(curso);
		ListaCurso.add(curso2);

		Alumno alumno = new Alumno("Pancracisosas", "Saldassñsos", ListaCurso );
		alu.save(alumno);
	}
	
}
