package com.cucumberpom.utils;

import java.io.*;
import java.util.*;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import freemarker.core.ReturnInstruction.Return;

public class MetodosGenerales {

	// Método estático que recibe la ruta del archivo excel, búsca fila "Disponible"
	public static Map<String, String> obtenerRegistroDisponibleYMarcarUsado(String rutaArchivo) {

		/*
		 * Mapa donde se almacenara la información de la fila encontrada (clave=nombre
		 * columna. valor= valor celda )
		 */
		Map<String, String> filaLeida = new HashMap<>();

		try (// Abre excel indicado en la "rutaArchivo"
				FileInputStream fis = new FileInputStream(rutaArchivo);

				// Crea un objeto Workboox para leer archivos Excel
				Workbook workbook = new XSSFWorkbook(fis)) {

			// Obtener la primera hoja del archivo excel
			Sheet sheet = workbook.getSheetAt(0);

			// Lee la primera fila que corresponde al encabezado con los nombre de la
			// columna
			Row encabezado = sheet.getRow(0);

			// Búsca el indice de la columna llanada "Estado"
			int colEstado = obtenerIndiceColumna(encabezado, "Estado");

			// Si no encuentra la columna "Estado", muestra error y retorna el mapa vacio
			if (colEstado == -1) {
				System.err.println("No se encontro la columna Estado");
				return filaLeida;
			}
			// Recorre todas las filas empezande desde la segunda(Indice 1), la primera es
			// el encabezado
			for (int i = 1; i <= sheet.getLastRowNum(); i++) {
				Row fila = sheet.getRow(i);
				if (fila == null)
					continue; // Si la fila es vacia para a la siguiente. Si hay dato no sigue como es nuestro
								// caso

				// Obtiene la celda correspondiente a la columna estado
				Cell estadoCell = fila.getCell(colEstado);
				if (estadoCell == null)
					continue; // Si la celda es nula sigue con la siguiente fila. Si hay dato se queda ahi

				// Se asegura de que el valor de la celda se lea como texto
				estadoCell.setCellType(CellType.STRING);
				String estado = estadoCell.getStringCellValue().trim();// Obtiene el estado limpio de espacios

				// Si el estado es "Disponible"
				if ("Disponible".equalsIgnoreCase(estado)) {
					/*
					 * Lee todos los valoresde la fila y los guarda en el mapa junto con el nombre
					 * de la columna
					 */
					for (int j = 0; j < encabezado.getLastCellNum(); j++) {
						String clave = encabezado.getCell(j).getStringCellValue().trim();
						Cell valorCell = fila.getCell(j);
						if (valorCell == null)
							continue; // Si la celda esta vacia la omite

						valorCell.setCellType(CellType.STRING);
						String valor = valorCell.getStringCellValue().trim();
						filaLeida.put(clave, valor);
					}
					break; // Sale del ciclo porque ya encontró la primera fila dispinible
				}

			}

		} catch (Exception e) {
			e.printStackTrace();// Muestra cualquier error al leer el archivo
		}
		return filaLeida;

	}

	private static int obtenerIndiceColumna(Row encabezado, String nombreColumna) {
		for (int i = 0; i < encabezado.getLastCellNum(); i++) {
			Cell cell = encabezado.getCell(i);
			if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase(nombreColumna)) {
				return i;
			}
		}
		return -1;
	}
	
	// Esté método búsca el primer registro con estado "Disponible" en el excel y lo
	// cambia a estado "Usado", Escribe

	public static void marcarPrimerDisponibleComoUsado(String rutaArchivo) {
	    try (FileInputStream fis = new FileInputStream(new File(rutaArchivo));
	         Workbook workbook = new XSSFWorkbook(fis)) {

	        Sheet sheet = workbook.getSheetAt(0);
	        Row encabezado = sheet.getRow(0);
	        int colEstado = -1;

	        // Buscar la columna "Estado"
	        for (int i = 0; i < encabezado.getLastCellNum(); i++) {
	            Cell cell = encabezado.getCell(i);
	            if (cell != null && cell.getStringCellValue().trim().equalsIgnoreCase("Estado")) {
	                colEstado = i;
	                break;
	            }
	        }

	        if (colEstado == -1) return;

	        // Buscar la primera fila con estado "Disponible"
	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Row fila = sheet.getRow(i);
	            if (fila == null) continue;

	            Cell estadoCell = fila.getCell(colEstado);
	            if (estadoCell == null) continue;

	            estadoCell.setCellType(CellType.STRING);
	            String estado = estadoCell.getStringCellValue().trim();

	            if ("Disponible".equalsIgnoreCase(estado)) {
	                estadoCell.setCellValue("Usado");

	                try (FileOutputStream fos = new FileOutputStream(new File(rutaArchivo))) {
	                    workbook.write(fos);
	                }
	                break;
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public static void recorrerCombos(WebDriver driver, int numeroUbicación) {
		Actions actions = new Actions(driver);
		for (int i = 0; i <= numeroUbicación; i++) {
			actions.sendKeys(Keys.ARROW_DOWN).perform();
		}
		actions.sendKeys(Keys.ENTER).perform();
		
	}
}
