// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z50 {
    public final y50 a;
    public final int b;
    public final tm6 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public z50(AudioTrack audioTrack, tm6 tm6Var) {
        this.a = new y50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = tm6Var;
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
            une.a();
        }
    }
}
