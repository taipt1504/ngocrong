package org.microemu.log;

import emu.cK968;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/log/QueueAppender.class */
public class QueueAppender implements LoggerAppender {
    public /* synthetic */ List b = new LinkedList();
    public /* synthetic */ int a;

    public synchronized void clear() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.clear();
        }
    }

    public LoggingEvent poll() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b.size() != 0) {
            return (LoggingEvent) this.b.remove(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // org.microemu.log.LoggerAppender
    public void append(LoggingEvent lIlIllIIlIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b.add(lIlIllIIlIlIIlI);
        if (this.b.size() > this.a) {
            this.b.remove(((cK968.K[11] + 249) ^ 885) - 790947335);
        }
    }

    public QueueAppender(int lIlIllIIlIllIII) {
        this.a = lIlIllIIlIllIII;
    }
}
