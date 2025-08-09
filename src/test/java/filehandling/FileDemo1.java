package filehandling;

import java.io.File;
import java.io.IOException;

public class FileDemo1 {

	public static void main(String[] args) throws IOException {
		
		File f1= new File("C:\\FLM DEC 5th\\Mar19th.txt");
		
		f1.createNewFile();
		
		System.out.println("End of program..");
	}

}
