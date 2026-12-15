// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class z45 {
    public static final z45 c = new z45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public z45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            ji6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
