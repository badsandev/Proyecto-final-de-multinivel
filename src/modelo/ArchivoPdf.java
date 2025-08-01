package modelo;

import com.google.zxing.*;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.List;

/**
 * La clase ArchivoPdf permite generar una factura en formato PDF, incluyendo los detalles
 * de la venta, códigos de barras y un código QR con información resumida.
 * 
 * Utiliza la librería iText para la creación del PDF y ZXing para generar el código QR.
 * 
 * Autor: Juann
 */
public class ArchivoPdf {

    /**
     * Representa el archivo de destino donde se guardará el PDF generado.
     */
    private File rutaDestino;

    /**
     * Genera un archivo PDF a partir de los datos contenidos en una factura de venta.
     * Incluye: título, datos del cliente, tabla de productos, total, código QR y código de barras.
     *
     * @param factura Objeto de tipo FacturaVenta que contiene la información para el PDF.
     */
    public void generarFactura(FacturaVenta factura) {
        try {
            Document doc = new Document(PageSize.A4, 20, 20, 20, 20);
            colocarDestino(factura.getIdFactura());

            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(rutaDestino));
            doc.open();

            // Definición de estilos
            Font tituloFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
            Font normalFont = new Font(Font.FontFamily.HELVETICA, 12);
            Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);

            // Encabezado de la factura
            Paragraph titulo = new Paragraph("FACTURA DE VENTA", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(titulo);

            doc.add(new Paragraph("Factura N°: " + factura.getIdFactura(), boldFont));
            doc.add(new Paragraph("Fecha: " + factura.getFecha(), boldFont));
            doc.add(new Paragraph("Método de Pago: " + factura.getMetodoPago(), boldFont));
            doc.add(Chunk.NEWLINE);

            // Datos del cliente
            doc.add(new Paragraph("Datos del Cliente:", boldFont));
            doc.add(new Paragraph("Nombre: " + factura.getObjCliente().getNombre(), normalFont));
            doc.add(new Paragraph("Cédula: " + factura.getObjCliente().getNumeroId(), normalFont));
            doc.add(new Paragraph("Teléfono: " + factura.getObjCliente().getTelefono(), normalFont));
            doc.add(new Paragraph("Correo: " + factura.getObjCliente().getCorreo(), normalFont));
            doc.add(Chunk.NEWLINE);

            // Tabla de detalles
            PdfPTable tabla = new PdfPTable(5);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{3, 2, 2, 2, 2});

            tabla.addCell(celda("Producto", boldFont));
            tabla.addCell(celda("Tipo", boldFont));
            tabla.addCell(celda("Cantidad", boldFont));
            tabla.addCell(celda("Unitario", boldFont));
            tabla.addCell(celda("Subtotal", boldFont));

            for (DetalleFactura df : factura.getDetalles()) {
                tabla.addCell(celda(df.getObjMenu().getNombre(), normalFont));
                tabla.addCell(celda(df.getObjMenu().getNombreTipoMenu(), normalFont));
                tabla.addCell(celda(String.valueOf(df.getCantidad()), normalFont));
                tabla.addCell(celda(String.format("$%,.0f", df.getPrecioUnitario()), normalFont));
                tabla.addCell(celda(String.format("$%,.0f", df.getSubtotal()), normalFont));
            }

            doc.add(tabla);
            doc.add(Chunk.NEWLINE);

            // Total a pagar
            double total = factura.calcularPrecioTotal();
            Paragraph totalFinal = new Paragraph("TOTAL A PAGAR: " + String.format("$%,.0f", total), boldFont);
            totalFinal.setAlignment(Element.ALIGN_RIGHT);
            doc.add(totalFinal);
            doc.add(Chunk.NEWLINE);

            // Generación del código QR y código de barras
            String datosQR = "Cliente ID: " + factura.getObjCliente().getNumeroId()
                    + "\nFecha: " + factura.getFecha()
                    + "\nFactura: " + factura.getIdFactura();

            Image qr = generarQR(datosQR);
            qr.scaleToFit(80, 80);

            Image codebar = generarCodeBar(writer, factura.getIdFactura());
            codebar.scaleToFit(300, 50);

            PdfPTable tablaCodigos = new PdfPTable(2);
            tablaCodigos.setWidthPercentage(100);
            tablaCodigos.setWidths(new int[]{1, 3});

            PdfPCell qrCell = new PdfPCell(qr);
            qrCell.setBorder(Rectangle.NO_BORDER);
            qrCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            tablaCodigos.addCell(qrCell);

            PdfPCell cbCell = new PdfPCell(codebar);
            cbCell.setBorder(Rectangle.NO_BORDER);
            cbCell.setHorizontalAlignment(Element.ALIGN_LEFT);
            tablaCodigos.addCell(cbCell);

            doc.add(tablaCodigos);
            doc.close();

            JOptionPane.showMessageDialog(null, "Factura generada correctamente en PDF");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al generar PDF: " + e.getMessage());
        }

        // Intentar abrir el archivo PDF generado
        try {
            if (Desktop.isDesktopSupported()) {
                File archivoPDF = new File(getRutaDestino() + ".pdf");
                if (archivoPDF.exists()) {
                    Desktop.getDesktop().open(archivoPDF);
                    JOptionPane.showMessageDialog(null, "Factura generada y abierta correctamente.");
                }
            } else {
                System.out.println("El entorno gráfico no soporta Desktop. No se puede abrir el archivo automáticamente.");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "No se pudo abrir el archivo PDF automáticamente.\n" + e.getMessage());
        }
    }

    /**
     * Establece la ruta de destino donde se guardará el archivo PDF.
     *
     * @param idFactura Identificador de la factura.
     */
    private void colocarDestino(String idFactura) {
        String ruta = System.getProperty("user.dir") + File.separator + "FacturasGeneradas";
        new File(ruta).mkdirs();
        this.rutaDestino = new File(ruta, "factura_" + idFactura + ".pdf");
    }

    /**
     * Crea y retorna una celda personalizada para la tabla PDF.
     *
     * @param texto Contenido de la celda.
     * @param font Fuente utilizada.
     * @return Objeto PdfPCell con estilo aplicado.
     */
    private PdfPCell celda(String texto, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, font));
        cell.setPadding(5);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }

    /**
     * Genera un código QR a partir de un texto recibido como parámetro.
     *
     * @param datos Texto a codificar.
     * @return Objeto Image con el QR generado.
     * @throws WriterException Si hay error en la codificación del QR.
     * @throws IOException Si hay error en la generación de la imagen.
     * @throws BadElementException Si hay error al crear la imagen para iText.
     */
    private Image generarQR(String datos) throws WriterException, IOException, BadElementException {
        int ancho = 100, alto = 100;
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix matrix = qrCodeWriter.encode(datos, BarcodeFormat.QR_CODE, ancho, alto);
        BufferedImage image = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = image.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);
        g.setColor(Color.BLACK);
        for (int i = 0; i < ancho; i++) {
            for (int j = 0; j < alto; j++) {
                if (matrix.get(i, j)) {
                    g.fillRect(i, j, 1, 1);
                }
            }
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);
        return Image.getInstance(baos.toByteArray());
    }

    /**
     * Genera un código de barras basado en el ID de la factura.
     *
     * @param writer Instancia de PdfWriter asociada al documento PDF.
     * @param data Texto a codificar en el código de barras.
     * @return Objeto Image con el código de barras generado.
     */
    private Image generarCodeBar(PdfWriter writer, String data) {
        PdfContentByte cb = writer.getDirectContent();
        Barcode128 barcode = new Barcode128();
        barcode.setCode(data);
        barcode.setCodeType(Barcode128.CODE128);
        return barcode.createImageWithBarcode(cb, BaseColor.BLACK, BaseColor.BLACK);
    }

    /**
     * Retorna el archivo donde se almacenó el PDF generado.
     * 
     * @return Objeto File que representa el archivo PDF.
     */
    public File getRutaDestino() {
        return rutaDestino;
    }
}
