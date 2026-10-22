package nro.model;

public final class TaskOrder {
   public int count;
   public short maxCount;
   public int taskId;
   public String name;
   public String description;
   public int killId;

   public TaskOrder(byte id, short taskCount, short taskMaxCount, String taskName, String taskDescription, byte taskKillId, byte mapId) {
      this.count = taskCount;
      this.maxCount = taskMaxCount;
      this.taskId = id;
      this.name = taskName;
      this.description = taskDescription;
      this.killId = taskKillId;
   }
}
