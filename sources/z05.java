// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class z05 {
    public static final z05 b = new z05(Float.POSITIVE_INFINITY);
    public final float a;

    public z05(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            no5.i("epsY must be >= 0");
            throw null;
        }
        this.a = f;
    }
}
