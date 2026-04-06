import ytu.pdf.convert.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Scanner;

public class Main {
	private static final Logger log = LogManager.getLogger(Main.class);

	public static void main (String[] args) {
		pdfRedaction();
	}


	public static void pdfRedaction () {
		log.info("============ PDF REDACTION. ============");
		Actions.fileToImg();

		Scanner scanner = new Scanner(System.in);
		log.warn("Modify images, then press a key to continue.");
		scanner.nextLine();

		Actions.imagesToFile();
	}


	public static void pdfPagesOrdering () {
		log.info("========= REORDERING PDF PAGES =========");
		Actions.folderToImg();

		Scanner scanner = new Scanner(System.in);
		log.warn("Rename images to put them in order, then push a key to continue.");
		scanner.nextLine();

		Actions.imagesToFile();
	}

}
