// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v60 {
    public final u60 a;
    public final int b;
    public final qb5 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public v60(AudioTrack audioTrack, qb5 qb5Var) {
        this.a = new u60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = qb5Var;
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
            w5c.e();
        }
    }
}
