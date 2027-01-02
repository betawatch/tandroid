// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class y15 {
    public static final y15 c = new y15(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public y15(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ld6.l("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
