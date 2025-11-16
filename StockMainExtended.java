import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class StockMainExtended {
    private static String incomingfile = "shipment.txt";
	private static String filename = "stock.txt";
	private static ArrayList<StockItem> stockItems = new ArrayList<StockItem>();
    private static ArrayList<IncomingStock> incomingStock = new ArrayList<IncomingStock>();

	public static void main(String[] args) {
		System.out.printf("*** STOCK MANAGEMENT PROGRAM ***");
		Scanner input = new Scanner(System.in);
		
		if (ReadFile() & ReadIncFile()) {
			System.out.printf("\nRead %d stock items from file %s and read %d stock items from file %s", stockItems.size(), filename, incomingStock.size(), incomingfile);
			
			int choice = 0;
			while (choice!=10) {
				System.out.printf("\n\n%s\n%s\n%s\n%s\n%s\n%s\n%s\n%s\n%s\n%s",
						"1) List Stock Items",
						"2) Add Stock",
						"3) Remove Stock",
						"4) Save File",
						"5) Add New Stock Item",
                        "6) Delete a Stock Item",
                        "7) List Low Stock Items",
                        "8) Record Incoming Stock Shipment",
                        "9) Calculate Cost of All Stock",
                        "10) Exit");
				System.out.printf("\nCommand > ");
				
				choice = input.nextInt();
				
				switch (choice) {
					case 1:
						ListStockItems();
						break;
						
					case 2:
						AddStock();
						break;
						
					case 3:
						RemoveStock();
						break;	
						
					case 4:
						WriteFile();
						break;
                    case 5:
                        AddItem();
                        break;
                    case 6:
                        DeleteItem();
                        break;    
                    case 7:
                        ListLowStock();
                        break;    
                    case 8:
                        RecordIncomingStock();
                        break;    
                    case 9:
                        CalculateCost();
                        break;    
				}
			}
		}
		
		System.out.printf("\nProgram ended.\n");	
	}
	
	private static void ListStockItems() {
		for (int i=0; i<stockItems.size(); i++) {
			stockItems.get(i).Print(i);
		}
	}
	
	private static void AddStock() {
		Scanner input = new Scanner(System.in);
		System.out.printf("\nItem number? (0-%d) > ", stockItems.size()-1);
		int idx = input.nextInt();
		
		if (idx>=0 && idx<stockItems.size()) {
			System.out.printf("\nAdd how much? > ");
			int num = input.nextInt();
			stockItems.get(idx).ChangeStockLevel(num);
		}		
	}
	
	private static void RemoveStock() {
		Scanner input = new Scanner(System.in);
		System.out.printf("\nItem number? (0-%d) > ", stockItems.size()-1);
		int idx = input.nextInt();
		
		if (idx>=0 && idx<stockItems.size()) {
			System.out.printf("\nRemove how much? > ");
			int num = input.nextInt();
			stockItems.get(idx).ChangeStockLevel(-num);
		}		
	}

    private static boolean ReadIncFile() {
		try (Scanner input = new Scanner(Paths.get(incomingfile))) {
			int numStockItems = Integer.parseInt( input.nextLine() );
			for (int i = 0; i<numStockItems; i++) {
				IncomingStock si = IncomingStock.Deserialize(input);
				incomingStock.add(si);
			}
			input.close();
		}
		catch (IOException e) {
			System.out.printf("\nCannot load file %s\n", incomingfile);
			return false;
		}	
		
		return true;
	}

	private static boolean ReadFile() {
		try (Scanner input = new Scanner(Paths.get(filename))) {
			int numStockItems = Integer.parseInt( input.nextLine() );
			for (int i = 0; i<numStockItems; i++) {
				StockItem si = StockItem.Deserialize(input);
				stockItems.add(si);
			}
			input.close();
		}
		catch (IOException e) {
			System.out.printf("\nCannot load file %s\n", filename);
			return false;
		}	
		
		return true;
	}
	
	private static void WriteFile() {
		File f = new File(filename);
		if (f.exists())
			f.delete(); // delete it so that we can re-write it
		
		try {
			if (f.createNewFile()) {
				FileWriter fw = new FileWriter(f);
				
				// write how many stock items we have
				fw.write( Integer.toString(stockItems.size()) ); 
				fw.write("\n");
				
				// then serialize each stock item
				for (int i=0; i<stockItems.size(); i++)
					stockItems.get(i).Serialize(fw);
			
				fw.close();
				System.out.printf("\n*** FILE SAVED ***");	
			}
		} 
		catch (IOException e) {
			e.printStackTrace();
		}
	}

    private static void AddItem(){
        Scanner input = new Scanner(System.in);
		System.out.print("\nName of New Stock Item > ");
		String name = input.nextLine();
        System.out.print("\nCost Price > ");
		float costPrice = input.nextFloat();
        System.out.print("\nSale Price > ");
		float salePrice = input.nextFloat();
        int StockLevel = 0;
        StockItem newStock = new StockItem(name, StockLevel, costPrice, salePrice);
        stockItems.add(newStock);
        System.out.printf("\n%s added to StockItems. We now have %d items.", name, stockItems.size());
    }
	
    private static void DeleteItem(){
        Scanner input = new Scanner(System.in);
		System.out.printf("\nDelete which Stock Item number? (0-%d) >", stockItems.size() - 1);
		int idx = input.nextInt();
      //  StockItem name = stockItems.get(idx);
        if (idx>=0 && idx<stockItems.size()) {
		System.out.printf("\n%s deleted from StockItems.", stockItems.get(idx).GetName(idx)); //pass name at index
            stockItems.remove(idx);
            System.out.printf(" We now have %d items.\n", stockItems.size());
    }
    }
    private static void ListLowStock(){
        System.out.println("We have less than 5 of the following items: ");
        for (int idx=0; idx<stockItems.size(); idx++) {
			if(stockItems.get(idx).GetStockLevel(idx)<5){
                //System.out.printf("\n%d\n", stockItems.get(idx).GetStockLevel(idx));
            stockItems.get(idx).Print(idx);
            }
        }
    }
    
    private static void RecordIncomingStock(){
        //Read File
        //if(ReadIncFile()){
            //System.out.printf("\nRead %d stock items from file %s", incomingStock.size(), incomingfile);
                //for (int i=0; i<incomingStock.size(); i++) {
                    //incomingStock.get(i).Print(i);
		//}
            int numIncStock = incomingStock.size();
			for (int idx = 0; idx<numIncStock; idx++) {
				String incStockName = incomingStock.get(idx).GetincName();
                int incStockAmount = incomingStock.get(idx).GetincStockLevel();
                boolean StockItemExists = false;
				for(int jdx = 0; jdx<numIncStock; jdx++){
                    if(stockItems.get(jdx).GetName(jdx).equals(incStockName)){
                        stockItems.get(jdx).ChangeStockLevel(incStockAmount);
                        StockItemExists = true;
                    }
                }
                if (!StockItemExists){
                    System.out.printf("\nERROR! No StockItem found with the name: %s", incStockName);
                }
			}
             //Print
        if(incomingStock.size() > 0){
            System.out.printf("\nRecorded %d items in shipment file", incomingStock.size());
        }
        }

    

    private static void CalculateCost(){
        int idx=0;
        int stock = 0;
        float cost = 0;
         float totalCost = 0;
         int totalStock = 0;
        for (idx=0; idx<stockItems.size(); idx++) {
            stock = stockItems.get(idx).GetStockLevel(idx);
            cost = stockItems.get(idx).GetCost(idx);
			totalCost += cost * stock;
            totalStock += stock;
            }
            System.out.printf("Our total stock is %d and total cost is %.2f", totalStock, totalCost);
    }
}


