import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class IncomingStock {
    private String incName;
	private int incStockLevel;
	
	public IncomingStock(String incName, int incStockLevel) {
		this.incName = incName;
		this.incStockLevel = incStockLevel;
	}
	
	public void Serialize(FileWriter fw) {
		try {
			fw.write(incName);
			fw.write("\n");
			fw.write( Integer.toString(incStockLevel) );
			fw.write("\n");
		} 
		catch (IOException e) {
			e.printStackTrace();
		}		
	}
	
	public static IncomingStock Deserialize(Scanner fileInput) {
		String n = fileInput.nextLine();
		int stock = Integer.parseInt( fileInput.nextLine() );
		
		return new IncomingStock(n, stock);
	}

    public void Print(int idx) {
		System.out.printf("\n%d> Name: %25s, Stock: %4d", 
				idx, incName, incStockLevel); 
	}
	
    public String GetincName() {
        return incName;
    }

    public int GetincStockLevel() {
        return incStockLevel;
    }
}
