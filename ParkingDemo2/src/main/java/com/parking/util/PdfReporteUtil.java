
package com.parking.util;

import com.itextpdf.barcodes.BarcodeQRCode;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.parking.model.Reporte;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PdfReporteUtil {
    
    public static void generarReporteDiario(Reporte r, LocalDate fecha, File archivo){
        
        //String nombreArchivo = "reporte_diario_" + fecha + ".pdf";
        
        try {
            PdfWriter writer = new PdfWriter(archivo);
            PdfDocument pdf = new PdfDocument(writer);
            Document doc = new Document(pdf);
            
            //logo
            Image logo = new Image(
                    ImageDataFactory.create(
                        PdfReporteUtil.class
                            .getResource("/com/parking/images/logo-parking.jpg")));
            logo.setWidth(100);
            logo.setHorizontalAlignment(
                    com.itextpdf.layout.properties.HorizontalAlignment.CENTER);
            
            doc.add(logo);
            
            //titulo
            doc.add(new Paragraph("REPORTE DIARIO - PARQUEADERO")
                .setBold()
                .setFontSize(18)
                .setTextAlignment(TextAlignment.CENTER));
            
            doc.add(new Paragraph("Fecha: " + fecha));
            doc.add(new Paragraph("\n"));
            
            //tabla
            
            Table table = new Table(2);
            table.addCell("Vehiculos");
            table.addCell(String.valueOf(r.getTotalVehiculos()));
            
            table.addCell("Carros");
            table.addCell(String.valueOf(r.getTotalCarros()));
            
            table.addCell("Motos");
            table.addCell(String.valueOf(r.getTotalMotos()));
            
            table.addCell("Total Recaudado");
            table.addCell("$ " + r.getTotalRecaudo());
            
            table.setTextAlignment(TextAlignment.CENTER);
            table.setHorizontalAlignment(HorizontalAlignment.CENTER);
            
            doc.add(table);
            
             // Pie
            doc.add(new Paragraph("\nGenerado el: " + LocalDate.now())
                    .setFontSize(9)
                    .setTextAlignment(TextAlignment.RIGHT));
            
            doc.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void generarReporteMensual(
            Reporte r,
            int mes,
            int anio,
            File archivo){
        
        try {
            PdfWriter writer = new PdfWriter(archivo);
            PdfDocument pdf = new PdfDocument(writer);
            Document doc = new Document(pdf);
            
            Image logo = new Image(
                    ImageDataFactory.create(
                            PdfReporteUtil.class
                                    .getResource("/com/parking/images/logo-parking.jpg")));
            logo.setWidth(100);
            logo.setHorizontalAlignment(
                    com.itextpdf.layout.properties.HorizontalAlignment.CENTER);

            doc.add(logo);
            
            doc.add(new Paragraph("REPORTE MENSUAL - PARQUEADERO")
                    .setBold()
                    .setFontSize(18)
                    .setTextAlignment(TextAlignment.CENTER));
            
            doc.add(new Paragraph("Periodo: " + mes + "/" + anio));
            doc.add(new Paragraph("\n"));
            
            Table table = new Table(2);
            table.addCell("Vehiculos");
            table.addCell(String.valueOf(r.getTotalVehiculos()));
            
            table.addCell("Carros");
            table.addCell(String.valueOf(r.getTotalCarros()));
            
            table.addCell("Motos");
            table.addCell(String.valueOf(r.getTotalMotos()));
            
            table.addCell("Total Recaudo");
            table.addCell("$ "+ r.getTotalRecaudo());
            
            table.setTextAlignment(TextAlignment.CENTER);
            table.setHorizontalAlignment(HorizontalAlignment.CENTER);
            
            doc.add(table);
            doc.add(new Paragraph("\nGenerado el: " + LocalDate.now())
                    .setFontSize(9)
                    .setTextAlignment(TextAlignment.RIGHT));
            
            doc.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    
    public static void generarReciboTermicoIngreso(
            String parqueadero,
            String placa,
            String tipo,
            LocalDateTime ingreso,
            File archivo){
        
        try {
            PageSize pageSize = new PageSize(165, 600);
            PdfWriter writer = new PdfWriter(archivo);
            PdfDocument pdf = new PdfDocument(writer);
            Document doc = new Document(pdf, pageSize);
            
            doc.setMargins(10, 5, 10, 5);
            
            PdfFont font = PdfFontFactory.createFont(StandardFonts.COURIER);
            doc.setFont(font).setFontSize(9);
            
            doc.add(new Paragraph(parqueadero)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER));
            
            doc.add(new Paragraph("PARQUEADERO\n")
                    .setTextAlignment(TextAlignment.CENTER));
            doc.add(new Paragraph("----------------------------"));
            
            doc.add(new Paragraph("PLACA: " + placa));
            doc.add(new Paragraph("TIPO: " + tipo));
            doc.add(new Paragraph("INGRESO: " + ingreso.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))));
            
            doc.add(new Paragraph("----------------------------"));
            
            doc.add(new Paragraph("Conserve este recibo").setTextAlignment(TextAlignment.CENTER));
            doc.add(new Paragraph("Para reclamar este vehiculo").setTextAlignment(TextAlignment.CENTER));
            
            
            //QR
            BarcodeQRCode qr = new BarcodeQRCode("PLACA: " + placa);
            Image qrImg = new Image(qr.createFormXObject(pdf));
            qrImg.setWidth(80);
            qrImg.setHorizontalAlignment(HorizontalAlignment.CENTER);
            doc.add(qrImg);
            
            doc.add(new Paragraph("\nGracias por su visita").setTextAlignment(TextAlignment.CENTER));
            
            doc.close();
            
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }
        
    }
    
    /*public static void generarReciboIngreso(String placa, String tipo, LocalDateTime horaIngreso, File archivo){
        
        try {
            PdfWriter writer = new PdfWriter(archivo.getAbsolutePath());
            PdfDocument pdf = new PdfDocument(writer);
            Document doc = new Document(pdf);
            
             Image logo = new Image(
                ImageDataFactory.create(
                    PdfReporteUtil.class
                        .getResource("/com/parking/images/logo-parking.jpg")));
             
             logo.setWidth(80);
             logo.setHorizontalAlignment(
                    com.itextpdf.layout.properties.HorizontalAlignment.CENTER
            );
             
             doc.add(logo);
             
             doc.add(new Paragraph("RECIBO DE INGRESO")
                        .setBold()
                        .setTextAlignment(TextAlignment.CENTER)
                        .setFontSize(16));
             
             doc.add(new Paragraph("\nPlaca: " + placa));
             doc.add(new Paragraph("Tipo: " + tipo));
             doc.add(new Paragraph("Hora ingreso: " + horaIngreso.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))));
             
             doc.add(new Paragraph("\nConserve este recibo para la salida")
                      .setFontSize(9)
                      .setTextAlignment(TextAlignment.CENTER));
             
             doc.close();
             
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }
    }*/

  
    
}
