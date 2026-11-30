// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vo6 extends Exception {
    public final String a;
    public final boolean b;
    public final uo6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vo6(np4 np4Var, ap6 ap6Var, boolean z, int i) {
        this(r3, ap6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + np4Var;
        String str2 = np4Var.t;
        StringBuilder l = b00.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public vo6(String str, Throwable th, String str2, boolean z, uo6 uo6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = uo6Var;
        this.d = str3;
    }
}
