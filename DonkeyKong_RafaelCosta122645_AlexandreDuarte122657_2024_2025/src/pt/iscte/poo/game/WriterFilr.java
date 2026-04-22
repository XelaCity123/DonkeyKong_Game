package pt.iscte.poo.game;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import pt.iscte.poo.gui.ImageGUI;

public class WriterFilr {
	
	public WriterFilr() {}
	
	public static List<String> read(String file) throws FileNotFoundException{
		List<String> list = new ArrayList<>();
			try (Scanner scanner = new Scanner(new File(file))){
				while(scanner.hasNextLine()) {
					 String line = scanner.nextLine().trim(); 
		                if (!line.isEmpty() && line.contains(" - ") && line.split(" - ")[0].matches("\\d+")) {
		                    list.add(line); 
		                }
		            }
			}
			return list;
		}
	
	public void write(String file, List<String> times) throws FileNotFoundException {
			try (PrintWriter printWriter = new PrintWriter(new File(file))){	
				for(String t : times) {
					printWriter.println(t);
					
				}
			}
		}
	
	public static void update(String file, int time, String name) throws FileNotFoundException {
		WriterFilr w = new WriterFilr();
		
		List<String> times = read(file);
			
		times.add(time + " - " + name);
		
		 
		
        times.sort(Comparator.comparingInt(t -> Integer.parseInt(t.split(" - ")[0])));
			
		if(times.size() > 10)
			times = times.subList(0, 10);
		
		w.write(file, times);
		
        String formattedOutput = String.join("\n", times);

		
		ImageGUI.getInstance().showMessage(file, formattedOutput);

	}
}
