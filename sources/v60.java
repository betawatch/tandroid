// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v60 {
    public final u60 a;
    public final int b;
    public final ob5 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public v60(AudioTrack audioTrack, ob5 ob5Var) {
        this.a = new u60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = ob5Var;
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
            qac.e();
        }
    }
}
