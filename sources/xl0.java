// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xl0 extends c20 {
    public final long b;
    public int c;

    public xl0(long j) {
        this.b = j;
    }

    @Override // c20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        zi4.h("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // c20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // c20
    public final void d() {
        this.c = 0;
    }

    @Override // c20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}
