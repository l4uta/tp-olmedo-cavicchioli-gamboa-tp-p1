package juego;


import java.awt.Color;
import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	
	private Entorno entorno;
	private Panel panel;
	
	private static int filas = 5;
	private static int columnas = 10;
	private static int casilla = 80;
	private static int inicioX = 80;
	private static int inicioY = 180;
	private Planta[][] tablero;
	Image imgFondo;
	Image imgPlanta;
	
	
	Juego()
	{
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Proyecto para TP", 800, 600);
		
		// Inicializar lo que haga falta para el juego
		imgFondo = Herramientas.cargarImagen("imagen/Mapa.png");
		imgPlanta = Herramientas.cargarImagen("imagen/Planta.png");
		
		this.tablero = new Planta [filas][columnas];
		
		int filaEjemplo = 2;
		int columnaEjemplo = 3;
		Planta girasol = new Planta(filaEjemplo, columnaEjemplo, 50, "imagen/Planta.png"); 
		this.tablero[filaEjemplo][columnaEjemplo] = girasol;
		
		// Inicia el juego!
		this.entorno.iniciar();
	}

	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick()
	{
		entorno.dibujarImagen(imgFondo, 400, 300, 0, 1); 
		
		////////////////////////////////////////////////////////////////////
		// TABLERO NO TERMINADO
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				
				Planta plantaActual = this.tablero[i][j];
				if (plantaActual != null) {
					
					int x_centro = inicioX + j * casilla + casilla / 2;
					int y_centro = inicioY + i * casilla + casilla / 2;
					
					entorno.dibujarImagen(imgPlanta, x_centro, y_centro, 0, 0.3);
							}
					}
			}
		///////////////////////////////////////////////////////////////////
		//Mouse en panel
			//public void enLimites
			//if (entorno.mouseX()>=0 && entorno.mouseX()<=entorno.ancho() && 
			//		entorno.mouseY()>=0 && entorno.mouseY()<=entorno.alto()-500) {
			//		System.out.println("Click me!!"); }
			//}
		
		//public void botonSeleccion() {
			//Botón 1
			if (entorno.mouseX()>=20 && entorno.mouseX()<=entorno.ancho()-700 && 
				entorno.mouseY()>=10 && entorno.mouseY()<=entorno.alto()-510
				&& entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
				System.out.println("1"); }
			
			
			//Botón 2
			if (entorno.mouseX()>=140 && entorno.mouseX()<=entorno.ancho()-580 && 
					entorno.mouseY()>=10 && entorno.mouseY()<=entorno.alto()-510
					&& entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
					System.out.println("2"); }
			
			
			//Botón 3
			if (entorno.mouseX()>=262 && entorno.mouseX()<=entorno.ancho()-459 && 
					entorno.mouseY()>=10 && entorno.mouseY()<=entorno.alto()-510
					&& entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
					System.out.println("3"); }
	}
		

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
}
