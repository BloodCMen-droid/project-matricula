package cibertec.pe.Project_Matricula.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_Matricula")
public class Matricula {

	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  @Column (name = "cod_Matricula")
      private  int codigo;
	  
	  @Column (name = "periodo_Matricula")
      private String periodo;

	  //FK
	  @OneToOne
	  @JoinColumn(
			  name = "cod_Alumno" ,
			  referencedColumnName = "cod_Alumno"
			  )
	  private Alumno alumno;

	public Matricula() {}
	
	

	public Matricula(int codigo, String periodo, Alumno alumno) {
		
		this.codigo = codigo;
		this.periodo = periodo;
		this.alumno = alumno;
	}



	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	  
	  
}
