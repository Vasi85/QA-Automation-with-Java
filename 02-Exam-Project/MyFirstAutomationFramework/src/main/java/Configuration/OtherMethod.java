package Configuration;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

public class OtherMethod {

	public String clickboardData() throws UnsupportedFlavorException, IOException {

		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Clipboard clipboard = toolkit.getSystemClipboard();
		String clickboardData = (String) clipboard.getData(DataFlavor.stringFlavor);
		if (clickboardData != null) {
			System.out.println("The copied email address is:" + clickboardData);
		} else {
			System.out.println("It seems that the clickboardData is empty");
		}
		return clickboardData;
	}

}