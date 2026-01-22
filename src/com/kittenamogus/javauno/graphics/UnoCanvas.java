package com.kittenamogus.javauno.graphics;

import java.io.*;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.*;

public class UnoCanvas extends GameCanvas implements Runnable {
  Image card;
  Image[] nums = new Image[10];
  Image block;
  Image reverse;
  Image plus2;

  public UnoCanvas() {
    super(false);

    try {
      this.card = Image.createImage("/assets/cards/card.png");
      
      for (int i = 0; i < 10; i++) {
        this.nums[i] = Image.createImage(
        String.format("/assets/cards/numbers/%d.png", i));
      }
       
      block = Image.createImage("/assets/cards/numbers/BLOCK.png");
      reverse = Image.createImage("/assets/cards/numbers/REVERSE.png");
      plus2 = Image.createImage("/assets/cards/numbers/PLUS2.png");
    } catch (IOException e) {
      System.out.println("Sprite is null!");
    }
  }

  public void run() {
  }

  public void stop() {
  }

  public void paint(Graphics g) {

    int w = getWidth();
    int h = getHeight();

    // Fill table
    g.setColor(0x003424);
    g.fillRect(0, 0, w, h);

    // Test images
    g.setColor(0x002516);

    for (int i = 0; i < 4; i++) {
      if (card != null) {
        int cardPosW = (2 // Screen border spacing
            - 32 / 4 // Half card to left
            + i * 32 // Offset by 32px(card width) for each card
            + 4 * i // Offset by 4px(spacing) for each card
        );
        int cardPosH = (h // Height
            - 48 // Card height
            - 2 // Screen border spacing
            - 8 // For 'Menu' button
            - 4 // 'Menu' button spacing
        );

        if (i == 1) {
          g.fillRect(cardPosW + 2, cardPosH, 32, 48);
          cardPosH -= 8; // Raise 2nd card up by 8px
        }

        int numPosW = cardPosW + 8;
        int numPosH = cardPosH + 12;

        g.drawImage(card, cardPosW, cardPosH, Graphics.TOP | Graphics.LEFT); // Card
        g.drawImage(nums[i + 4], numPosW, numPosH, Graphics.TOP | Graphics.LEFT); // Number
      }
    }

    // Table card
    g.drawImage(card, 4, 4, Graphics.TOP | Graphics.LEFT);
    g.drawImage(plus2, 4 + 8, 4 + 12, Graphics.TOP | Graphics.LEFT);

    /*
     * 
     * g.setFont(Font.getFont(Font.FACE_PROPORTIONAL, Font.STYLE_PLAIN,
     * Font.SIZE_LARGE));
     * g.setColor(0xFFFFFF);
     * for (int i = 0; i < 6; i++) {
     * g.drawString("02" + " PLAYER", w - 4 - 48 - 16, 4 + i * (12), Graphics.TOP |
     * Graphics.LEFT);
     * }
     * 
     * g.setFont(Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN,
     * Font.SIZE_MEDIUM));
     * g.drawString("Menu", 4, h - 4 - 8, Graphics.TOP | Graphics.LEFT);
     * 
     * g.setFont(Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_LARGE));
     * g.drawString("===>", 4, 4 + 4 + 48, Graphics.TOP | Graphics.LEFT);
     * 
     */

  }
}
