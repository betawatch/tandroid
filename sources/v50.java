// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v50 {
    public final u50 a;
    public final int b;
    public final ha5 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public v50(AudioTrack audioTrack, ha5 ha5Var) {
        this.a = new u50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = ha5Var;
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
            wzb.a();
        }
    }
}
