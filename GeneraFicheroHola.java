package Principal;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GeneraFicheroHola {

	public static void main(String[] args) {

		String contenido = """
				<!DOCTYPE html>
				<html>
				    <head>
				        <meta charset="UTF-8">
				        <title>Ejercicio 1</title>
				    </head>
				    <body>
				        <h1>Hola mundo</h1>
				    </body>
				</html>
				""";

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("index.html"))) {
			writer.write(contenido);
			System.out.println("Archivo index.html generado correctamente");
		} catch (IOException e) {
			System.out.println("Error al generar el archivo: " + e.getMessage());
		}
	}
}
