// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zq6 extends Exception {
    public final String a;
    public final boolean b;
    public final yq6 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zq6(mr4 mr4Var, er6 er6Var, boolean z, int i) {
        this(r3, er6Var, r5, z, null, r10.toString());
        String str = "Decoder init failed: [" + i + "], " + mr4Var;
        String str2 = mr4Var.t;
        StringBuilder l = a10.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        l.append(Math.abs(i));
    }

    public zq6(String str, Throwable th, String str2, boolean z, yq6 yq6Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = yq6Var;
        this.d = str3;
    }
}
