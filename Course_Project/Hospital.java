package Course_Project;

import java.util.LinkedList;

public class Hospital implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
    private final int hospital_id;
    private String name;
    private LinkedList<Section> sections;

    public Hospital(String name, int hospital_id) {
        this.name = name;
        this.hospital_id = hospital_id;
        sections = new LinkedList<>();
    }
    public String getName() {
        return name;
    }

    public int getId() {
        return hospital_id;
    }

    public Section getSection(int sectionId) {
        for (Section section : sections) {
            if (section.getId() == sectionId) {
                return section;
            }
        }
        return null; 
    }

   
    public boolean addSection(Section section) throws DuplicateInfoExcpetion {
        if ( getSection(section.getId()) != null) {
            throw new DuplicateInfoExcpetion("Section with the same ID already exists.");
        }
        sections.add(section);
        return true; 
    }

    
    public void showSections() {
    	System.out.println("Sections of " +this.getName()+" :");
    	for (Section section : sections) {
    		if (sections.isEmpty())
    		  System.out.println("There are no sections in this hospital");
    		else {
    			
    			System.out.println(section.getName()+" ID "+section.getId());
    		}
    	}
    	System.out.println();
    }
    
    
    
	public LinkedList<Section> getSections() {
		return sections;
	}
	@Override
	public String toString() {
		return name + " id: "+ hospital_id;
	
	}
    
}

