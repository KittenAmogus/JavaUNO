package com.kittenamogus.javauno;

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.*;

import java.io.*;

import com.kittenamogus.javauno.bluetooth.*;
import com.kittenamogus.javauno.graphics.*;


class MainMenuForm extends Form {
	private StringItem hostGameLabel;
	private StringItem joinGameLabel;

	public MainMenuForm( CommandListener listener ) {
		super( "Main menu" );

		this.createLabels();
	}

	private void createLabels() {
		this.hostGameLabel = new StringItem( "Host", "Host Game");
		this.joinGameLabel = new StringItem( "Join", "Join Game");

		this.append( this.hostGameLabel );
		this.append( this.joinGameLabel );
	}
}


public class JavaUno extends MIDlet implements CommandListener {
	
	// Display
	private Display display;

	// Main menu
	private MainMenuForm mainMenuForm;

	// Game canvas
	private UnoCanvas gameCanvas;

	// Commands
	private Command exitCommand;
	
	// === INITIALIZATION ===

	public JavaUno() {
		System.out.println( "Initialised" );

		// Display
		this.display = Display.getDisplay( this );

		// Commands
		this.exitCommand = new Command( "EXIT", Command.EXIT, 1 );
		// this.mainMenuForm.addCommand( this.exitCommand );

		// Game canvas
		this.gameCanvas = new UnoCanvas();

		// Menu form
		this.mainMenuForm = new MainMenuForm( this );

		// this.display.setCurrent( this.mainMenuForm );
		this.display.setCurrent( this.gameCanvas );
		
		/*
		try {
			Bluetooth b = new Bluetooth();
		}
		catch (IOException e) {}
		*/
	}

	// === STANDART MIDLET FUNCTIONS ===

	public void startApp() {
		// while (true) {}
		this.gameCanvas.repaint();
	}

	public void pauseApp() {
		notifyPaused();
	}
	
	public void destroyApp( boolean unconditional ) {
		// this.myCanvas.stop();
		notifyDestroyed();
	}

	// === STANDART COMMAND LISTENER FUNCTIONS ===

	public void commandAction( Command c, Displayable d ) {
		if ( d == null ) { return; }
		if ( c == this.exitCommand ) { this.destroyApp( false ); }
	}
}

