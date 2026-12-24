// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class va5 {
    public static final va5 c = new va5(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public va5(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            wo6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
