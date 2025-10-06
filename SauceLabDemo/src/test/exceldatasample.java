package test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class exceldatasample {

	public static void main(String args[]) throws FileNotFoundException {
	String filepath="testdata.xlsx";
	
	//Create instance of fileinputstream
	
	FileInputStream fis =new FileInputStream(new File(filepath));

	}
}
