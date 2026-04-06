package ytu.pdf.convert;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Canvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;

import static com.itextpdf.kernel.geom.PageSize.A4;
import static ytu.pdf.util.Util.FILENAME;
import static ytu.pdf.util.Util.OUTPUT_FOLDER;


/**
 * Takes the image folder from configuration file and adds every image there to a new PDF.
 * The PDF is written in the output folder and name according to configuration.
 */
public class ImagesToPdf {

	private static final Logger log = LogManager.getLogger(ImagesToPdf.class);


	public static void run (File imgFolder) {

		try (PdfDocument pdf = generateDocument()) {
			Document doc   = new Document(pdf, A4, false);
			File[]   files = imgFolder.listFiles();
			for(int i = 0 ; i < files.length ; i++) {
				addImageToFile(files, i, pdf, doc);
			}
			log.info("Pdf file generated successfully.");
		} catch (NullPointerException | FileNotFoundException fnf) {
			log.error("The file was not found. {}", fnf.getMessage());
		} catch (MalformedURLException e) {
			log.error("The path is malformed. {}", e.getMessage());
		}
	}


	private static PdfDocument generateDocument () throws FileNotFoundException {
		String fullPath = OUTPUT_FOLDER + "/" + FILENAME;
		log.info("Generating file {}", fullPath);

		PdfWriter writer = new PdfWriter(fullPath);
		return new PdfDocument(writer);
	}


	private static void addImageToFile (File[] files, int i, PdfDocument pdf, Document doc) throws MalformedURLException {
		File f = files[i];
		// Add images to doc
		ImageData data = ImageDataFactory.create(f.getPath());
		Image     img  = new Image(data);
		img.scaleToFit(A4.getWidth(), A4.getHeight());
		img.setFixedPosition(0, 0);

		pdf.addNewPage();

		PdfCanvas canvas = new PdfCanvas(pdf.getPage(i + 1));
		Canvas    c      = new Canvas(canvas, doc.getPageEffectiveArea(A4), false);
		c.add(img);
		log.info("Page {} ajoutée : {}.", i + 1, f.getName());
		c.close();
	}
}
