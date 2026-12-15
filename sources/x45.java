// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class x45 {
    public static final x45 c = new x45(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public x45(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            hi6.j("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
