package javax.microedition.media.control;

import javax.microedition.media.Control;

public interface ToneControl extends Control {
   byte RESOLUTION = -4;
   byte BLOCK_START = -5;
   byte REPEAT = -9;
   byte SILENCE = -1;
   byte SET_VOLUME = -8;
   byte C4 = 60;
   byte PLAY_BLOCK = -7;
   byte TEMPO = -3;
   byte VERSION = -2;
   byte BLOCK_END = -6;

   void setSequence(byte[] toneSequence);
}
