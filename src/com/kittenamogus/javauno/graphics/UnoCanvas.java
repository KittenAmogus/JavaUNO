package com.kittenamogus.javauno.graphics;

import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.*;


public class UnoCanvas extends GameCanvas implements Runnable {
	private boolean running;
	private int frameCount;

	private int keyStates;

	public UnoCanvas() {
		super( true );  // to enable getKeyStates
		setFullScreenMode( true );
	}

	public void start() {
		this.running = true;
		Thread t = new Thread( this );
		t.start();
	}

	public void stop() {
		this.running = false;
	}

	public void run() {
		while ( this.running ) {
			this.update();
			this.render();

			try {
				Thread.sleep( 1000 / 15 );
			}
			catch ( InterruptedException e ) {
				this.stop();
			}
		}
	}

	public void update() {
		this.frameCount ++;
	}

	public void render() {
		Graphics g = getGraphics();
		this.paint( g );
		this.flushGraphics();
	}

	public void paint( Graphics g ) {
		int w = getWidth();
		int h = getHeight();

		g.setColor( 0x00512C );
		g.fillRect( 0, 0, w, h );
	}
}

