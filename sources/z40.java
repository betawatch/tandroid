// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class z40 {
    public final y40 a;
    public final int b;
    public final vu2 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public z40(AudioTrack audioTrack, vu2 vu2Var) {
        this.a = new y40(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = vu2Var;
        a(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = -9223372036854775807L;
            this.e = System.nanoTime() / 1000;
            this.f = 10000;
            return;
        }
        if (i == 1) {
            this.f = 10000;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000;
        } else if (i == 4) {
            this.f = 500000;
        } else {
            knb.c();
        }
    }
}
