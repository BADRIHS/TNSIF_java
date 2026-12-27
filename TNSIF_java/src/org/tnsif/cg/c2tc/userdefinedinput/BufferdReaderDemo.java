package org.tnsif.cg.c2tc.userdefinedinput;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BufferdReaderDemo {

	public static void main(String[] args) throws IOException 
	{
		BufferedReader br=new BufferedReader(new FileReader ("/Users/badri/git/repository/TNSIF_java/src/org/tnsif/cg/c2tc/userdefinedinput/demo.txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();

	}

}