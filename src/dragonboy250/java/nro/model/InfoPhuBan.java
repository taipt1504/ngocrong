package nro.model;

import nro.GameCanvas;
import nro.util.MyVector;

public final class InfoPhuBan {
   public int maxLife = 1;
   public int typePB;
   public short idmapPaint;
   public String nameTeam1;
   public String nameTeam2;
   public short maxTime;
   public long timeStart;
   public int maxPoint;
   public int pointTeam1;
   public int pointTeam2;
   public int colorTeam1;
   public int colorTeam2;
   public int lifeTeam2;
   public int lifeTeam1;

   public final void updateLife(int type_PB, int team1Life, int team2Life) {
      this.typePB = type_PB;
      this.lifeTeam1 = team1Life;
      this.lifeTeam2 = team2Life;
   }

   public InfoPhuBan(int pbType, short mapIdPaint, String team1Name, String team2Name, int pointLimit, short timeLimit) {
      new MyVector("vecInfo chientruong");
      this.typePB = pbType;
      this.idmapPaint = mapIdPaint;
      this.nameTeam1 = team1Name;
      this.nameTeam2 = team2Name;
      this.maxTime = timeLimit;
      this.timeStart = GameCanvas.timeNow;
      this.maxPoint = pointLimit;
      if (this.maxPoint <= 0) {
         this.maxPoint = 1;
      }

      this.pointTeam1 = 0;
      this.pointTeam2 = 0;
      this.colorTeam1 = 4;
      this.colorTeam2 = 6;
   }
}
