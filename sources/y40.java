// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y40 {
    public final x40 a;
    public final int b;
    public final uu2 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public y40(AudioTrack audioTrack, uu2 uu2Var) {
        this.a = new x40(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = uu2Var;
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
