package org.microemu.device.ui;

import emu.EventDispatcherRunnableEvent;

public class EventDispatcher implements Runnable {
   public static final String EVENT_DISPATCHER_NAME = "event-thread";
   public static int maxFps = -1;
   public volatile boolean cancelled = false;
   public DispatchEvent head = null;
   public DispatchEvent tail = null;
   public PaintEvent scheduledPaintEvent = null;
   public PointerEvent scheduledPointerDraggedEvent = null;
   public Object serviceRepaintsLock = new Object();
   public long lastPaintEventTime = 0L;

   public final void cancel() {
      this.cancelled = true;
      synchronized (this) {
         this.notify();
      }
   }

   public void post(DispatchEvent event) {
      event.run();
   }

   public void put(DispatchEvent event) {
      synchronized (this) {
         if (event instanceof PaintEvent && this.scheduledPaintEvent != null) {
            this.scheduledPaintEvent.merge((PaintEvent)event);
         } else if (event instanceof PointerEvent && this.scheduledPointerDraggedEvent != null && PointerEvent.getType((PointerEvent)event) == 2) {
            PointerEvent.setX(this.scheduledPointerDraggedEvent, PointerEvent.getX((PointerEvent)event));
            PointerEvent.setY(this.scheduledPointerDraggedEvent, PointerEvent.getY((PointerEvent)event));
         } else {
            if (event instanceof PaintEvent) {
               this.scheduledPaintEvent = (PaintEvent)event;
            }

            if (event instanceof PointerEvent && PointerEvent.getType((PointerEvent)event) == 2) {
               this.scheduledPointerDraggedEvent = (PointerEvent)event;
            }

            if (this.tail != null) {
               this.tail.next = event;
            }

            this.tail = event;
            if (this.head == null) {
               this.head = event;
            }

            this.notify();
         }
      }
   }

   public void put(Runnable runnable) {
      this.put(new EventDispatcherRunnableEvent(this, runnable));
   }

   public void serviceRepaints() {
      synchronized (this.serviceRepaintsLock) {
         synchronized (this) {
            if (this.scheduledPaintEvent == null) {
               return;
            }
         }

         try {
            this.serviceRepaintsLock.wait();
         } catch (InterruptedException interruptedexception) {
         }
      }
   }

   @Override
   public void run() {
      while (!this.cancelled) {
         DispatchEvent dispatchevent = null;
         synchronized (this) {
            if (this.head != null) {
               dispatchevent = this.head;
               long i;
               if (maxFps > 0 && dispatchevent instanceof PaintEvent && (i = System.currentTimeMillis() - this.lastPaintEventTime) < 1000 / maxFps) {
                  dispatchevent = null;

                  try {
                     this.wait(1000 / maxFps - i);
                  } catch (InterruptedException interruptedexception1) {
                  }
               }

               if (dispatchevent != null) {
                  this.head = dispatchevent.next;
                  if (this.head == null) {
                     this.tail = null;
                  }

                  if (dispatchevent instanceof PointerEvent && PointerEvent.getType((PointerEvent)dispatchevent) == 2) {
                     this.scheduledPointerDraggedEvent = null;
                  }
               }
            } else {
               try {
                  this.wait();
               } catch (InterruptedException interruptedexception) {
               }
            }
         }

         if (dispatchevent != null) {
            if (dispatchevent instanceof PaintEvent) {
               synchronized (this.serviceRepaintsLock) {
                  this.scheduledPaintEvent = null;
                  this.lastPaintEventTime = System.currentTimeMillis();
                  this.post(dispatchevent);
                  this.serviceRepaintsLock.notifyAll();
               }
            } else {
               this.post(dispatchevent);
            }
         }
      }
   }
}
