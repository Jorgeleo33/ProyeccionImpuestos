package com.corella.proyeccionimpuestos.features.proyecciones.services;

import com.corella.proyeccionimpuestos.shared.utils.models.proyecciones.ProyeccionData;
import com.corella.proyeccionimpuestos.shared.utils.models.proyecciones.RespuestaProyeccion;
import com.google.gson.Gson;
import static com.corella.proyeccionimpuestos.shared.utils.AppConfig.API_URL;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import com.corella.proyeccionimpuestos.shared.utils.models.declaraciones.Declaracion;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.BaseColor;

public class ProyeccionService {
    private final HttpClient clienteHttp = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public ProyeccionData calcularProyeccion(String clienteId, int anio) {
        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL + "/proyecciones?cliente_id=" + clienteId + "&anio=" + anio))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                RespuestaProyeccion parseada = gson.fromJson(respuesta.body(), RespuestaProyeccion.class);
                if (parseada.success()) {
                    return parseada.data();
                } else {
                    System.out.println("Error de lógica del servidor: " + parseada.message());
                }
            } else {
                System.out.println("Error del servidor HTTP (" + respuesta.statusCode() + "): " + respuesta.body());
            }
        } catch (Exception e) {
            System.out.println("Error al calcular proyección: " + e.getMessage());
        }
        return null;
    }

    public boolean generarPdfProyeccion(ProyeccionData data, String nombreCliente, int anio, File archivoDestino, List<Declaracion> declaraciones) {
        if (data == null || archivoDestino == null) return false;

        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(archivoDestino));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font subtitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Font regularFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
            Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);

            Paragraph title = new Paragraph("Proyección de Impuestos - " + anio, titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Cliente: " + nombreCliente, subtitleFont));
            document.add(new Paragraph("\n"));

            // --- TABLA DE DECLARACIONES (REPORTE MENSUAL) ---
            if (declaraciones != null && !declaraciones.isEmpty()) {
                document.add(new Paragraph("Resumen de Declaraciones Mensuales", boldFont));
                document.add(new Paragraph("\n"));

                PdfPTable table = new PdfPTable(5); // Mes, Ventas, Compras, Ret. Renta, Ret. IVA
                table.setWidthPercentage(100);

                // Encabezados
                String[] encabezados = {"Mes", "Ventas", "Compras", "Ret. Renta", "Ret. IVA"};
                for (String enc : encabezados) {
                    PdfPCell cell = new PdfPCell(new Paragraph(enc, boldFont));
                    cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    cell.setPadding(5);
                    table.addCell(cell);
                }

                double totalV = 0, totalC = 0, totalRR = 0, totalRI = 0;

                for (Declaracion d : declaraciones) {
                    table.addCell(new PdfPCell(new Paragraph(String.valueOf(d.getMes()), regularFont)));
                    table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", d.getVentas()), regularFont)));
                    table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", d.getCompras()), regularFont)));
                    table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", d.getRetencion_renta()), regularFont)));
                    table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", d.getRetencion_iva()), regularFont)));

                    totalV += d.getVentas();
                    totalC += d.getCompras();
                    totalRR += d.getRetencion_renta();
                    totalRI += d.getRetencion_iva();
                }

                // Fila de Totales
                PdfPCell cellTotal = new PdfPCell(new Paragraph("TOTALES", boldFont));
                cellTotal.setHorizontalAlignment(Element.ALIGN_RIGHT);
                cellTotal.setPadding(5);
                table.addCell(cellTotal);

                table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", totalV), boldFont)));
                table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", totalC), boldFont)));
                table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", totalRR), boldFont)));
                table.addCell(new PdfPCell(new Paragraph("$" + String.format("%.2f", totalRI), boldFont)));

                document.add(table);

                double utilidad = totalV > totalC ? totalV - totalC : 0;
                double perdida = totalC > totalV ? totalC - totalV : 0;
                document.add(new Paragraph("Utilidad: $" + String.format("%.2f", utilidad), regularFont));
                document.add(new Paragraph("Pérdida: $" + String.format("%.2f", perdida), regularFont));
                document.add(new Paragraph("\n"));
            }

            // --- SECCIÓN DE PROYECCIÓN ---
            document.add(new Paragraph("Proyección Anual", subtitleFont));
            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Ventas Proyectadas: $" + String.format("%.2f", data.ventas_proyectadas()), regularFont));
            document.add(new Paragraph("Compras Proyectadas: $" + String.format("%.2f", data.compras_proyectadas()), regularFont));
            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Rango Aplicado", boldFont));
            if (data.rango_aplicado() != null) {
                document.add(new Paragraph("  Fracción Base: $" + String.format("%.2f", data.rango_aplicado().fraccion_base()), regularFont));
                document.add(new Paragraph("  Porcentaje Exceso: " + (data.rango_aplicado().porcentaje() * 100) + "%", regularFont));
            } else {
                document.add(new Paragraph("  No aplica", regularFont));
            }
            document.add(new Paragraph("\n"));

            Font totalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.RED);
            Paragraph total = new Paragraph("Impuesto Total Estimado: $" + String.format("%.2f", data.impuesto_total_estimado()), totalFont);
            document.add(total);

            document.close();
            return true;
        } catch (Exception e) {
            System.out.println("Error al generar PDF de proyección: " + e.getMessage());
            return false;
        }
    }
}
