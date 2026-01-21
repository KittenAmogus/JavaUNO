package com.kittenamogus.javauno.graphics;

import java.io.*;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.*;


public class UnoCanvas extends GameCanvas implements Runnable {
	Image img;
	
	public UnoCanvas() {
		super( false );

		try { 
			this.img = Image.createImage( "/assets/cards/card.png" );
		}
		catch (IOException e) {
			System.out.println( "Sprite is null!" );
		}
	}

	public void run() {}
	public void stop() {}

	public void paint( Graphics g ) {

		int w = getWidth();
		int h = getHeight();
		
		// Fill table
		g.setColor( 0x00512C );
		g.fillRect( 0, 0, w, h );

		// Test images
		g.setColor( 0x002516 );

		for ( int i=0; i<4; i++ ) {
			if ( img != null ) {
				int ww = 5 - (32 / 4) + (i * 32 + 4 * i);
				int hh = h - 48 - 4 - 8 - 4;

			if ( i == 1 )
				g.fillRect( ww + 2, hh, 32, 48 );

			g.drawImage( img, ( ww
				), hh + ((i==1 ? 1 : 0) * -8), Graphics.TOP | Graphics.LEFT );
			}
		}

		g.drawImage( img, 4, 4, Graphics.TOP | Graphics.LEFT );
		
		g.setFont( Font.getFont( Font.FACE_PROPORTIONAL, Font.STYLE_PLAIN, Font.SIZE_LARGE ) );
		g.setColor( 0xFFFFFF );
		for ( int i=0; i<6; i++ ) {
			g.drawString( "02" + " PLAYER", w - 4 - 48 - 16, 4 + i * (12), Graphics.TOP | Graphics.LEFT);
		}

		g.setFont( Font.getFont( Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_MEDIUM ) );
		g.drawString("Menu", 4, h - 4 - 8, Graphics.TOP | Graphics.LEFT);

		g.setFont( Font.getFont( Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_LARGE ) );
		g.drawString("===>", 4, 4 + 4 + 48, Graphics.TOP | Graphics.LEFT);

	}
}

