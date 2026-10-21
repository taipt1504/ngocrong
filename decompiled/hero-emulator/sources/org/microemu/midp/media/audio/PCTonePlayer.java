package org.microemu.midp.media.audio;

import emu.cK968;
import emu.ca;
import javax.microedition.media.Control;
import javax.microedition.media.Manager;
import org.microemu.midp.media.BasicPlayer;
import org.microemu.midp.media.RunnableInterface;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/audio/PCTonePlayer.class */
public class PCTonePlayer extends BasicPlayer implements RunnableInterface {
    public /* synthetic */ PCToneControl a;
    public /* synthetic */ ToneInfo d;
    public /* synthetic */ boolean c;
    public /* synthetic */ int b;

    @Override // org.microemu.midp.media.RunnableInterface
    public void setRunning(boolean lIIIllIlIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = lIIIllIlIllIlI;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            this.b = ((cK968.K[11] + 249) ^ 885) - 790947335;
            this.d = new ToneInfo();
            setRunning(cK968.K[4] ^ 903688167);
            while (isRunning() && this.b < this.a.sequence.length) {
                byte lIIIllIlIIIIIl = a();
                if (lIIIllIlIIIIIl == ((cK968.K[4] + 520) ^ 94) - 903688626) {
                    a();
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIIIllIlIIIIIl == cK968.K[14] - 586648948) {
                    this.d.setVolume(a());
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIIIllIlIIIIIl == cK968.K[5] - 1168746794) {
                    double lIIIllIlIIIIlI = 240.0d / (0.015625d * ((double) a()));
                    this.d.setLengthOfTime(((int) lIIIllIlIIIIlI) / (cK968.K[4] - 903688150));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIIIllIlIIIIIl == (cK968.K[7] ^ (-249687422))) {
                    this.d.setSleepDelay(a());
                    Thread.sleep(this.d.getSleepDelay());
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIIIllIlIIIIIl == (((cK968.K[12] ^ 401) + 864) ^ (-1055414154)) || lIIIllIlIIIIIl == ((cK968.K[6] + 244) ^ 242) - 368121919) {
                    playBlock();
                }
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            super.stop();
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception e) {
        }
    }

    @Override // javax.microedition.media.Controllable
    public Control getControl(String lIIIllIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!lIIIllIllIIlII.equals(CONTROL_TYPE)) {
            return null;
        }
        PCToneControl pCToneControl = this.a;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return pCToneControl;
    }

    @Override // org.microemu.midp.media.RunnableInterface
    public boolean isRunning() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public void close() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.midp.media.BasicPlayer, javax.microedition.media.Player
    public synchronized void start() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            new Thread(this).start();
            super.start();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception lIIIllIlllIIIl) {
            lIIIllIlllIIIl.printStackTrace();
        }
    }

    public PCTonePlayer() {
        try {
            this.a = new PCToneControl();
            setTimeBase(new ca());
        } catch (Exception lIIIllIllllIIl) {
            lIIIllIllllIIl.printStackTrace();
        }
    }

    public void playBlock() throws InterruptedException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIllIlIIlIIl = a();
        while (this.b < this.a.sequence.length) {
            int iA = a();
            lIIIllIlIIlIIl = iA;
            if (iA == ((cK968.K[11] + 249) ^ 885) - 790947341) {
                break;
            }
            if (lIIIllIlIIlIIl == (cK968.K[4] ^ (-903688167))) {
                Thread.sleep(this.d.getSleepDelay());
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIIIllIlIIlIIl == ((cK968.K[4] + 520) ^ 94) - 903688631) {
                a();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.d.setFrequency((int) (440.0d * Math.pow(2.0d, ((double) (lIIIllIlIIlIIl - (cK968.K[14] - 586648871))) / 12.0d)));
                Manager.playTone(this.d.getFrequency(), this.d.getLengthOfTime(), this.d.getVolume());
                Thread.sleep(this.d.getLengthOfTime() + (cK968.K[5] - 1168746771));
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (lIIIllIlIIlIIl == cK968.K[4] - 903688172) {
            a();
        }
    }

    public byte a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = this.a.sequence;
        int i2 = this.b;
        this.b = i2 + (((cK968.K[11] + 249) ^ 885) - 790947334);
        return bArr[i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // org.microemu.midp.media.BasicPlayer, javax.microedition.media.Player
    public synchronized void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            setRunning(((cK968.K[11] + 249) ^ 885) - 790947335);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception lIIIllIllIlIll) {
            lIIIllIllIlIll.printStackTrace();
        }
    }

    @Override // javax.microedition.media.Controllable
    public Control[] getControls() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public String getContentType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
