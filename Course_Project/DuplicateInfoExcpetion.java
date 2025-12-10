package Course_Project;

public class DuplicateInfoExcpetion extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public DuplicateInfoExcpetion ( String errorMessage ) { 
		super(errorMessage); 
	}
}

