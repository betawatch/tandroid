// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class w45 {
    public static final w45 c = new w45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public w45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            gi6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
