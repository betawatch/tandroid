// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y50 {
    public final x50 a;
    public final int b;
    public final pk6 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public y50(AudioTrack audioTrack, pk6 pk6Var) {
        this.a = new x50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = pk6Var;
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
            fce.a();
        }
    }
}
