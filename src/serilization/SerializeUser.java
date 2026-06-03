package serilization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializeUser {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		// 1. create object
		User user = new User(20, "Rakhi", 31);

		// 2. write data to this file
		FileOutputStream stream = new FileOutputStream("user.txt");

		// 3. create object of ObjectOutputStream and pass file to it
		ObjectOutputStream outputStream = new ObjectOutputStream(stream);

		// 4.write/convert data to stream
		outputStream.writeObject(user);

		outputStream.close();
		stream.close();

		System.out.println("Object is serialized..!!");

		// for Deserialization

		FileInputStream fis = new FileInputStream("user.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);

		User readuser = (User) ois.readObject();
		System.out.println(readuser.toString());

		ois.close();
		fis.close();

	}

}
