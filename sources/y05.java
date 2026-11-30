// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class y05 {
    public static final y05 b = new y05(Float.POSITIVE_INFINITY);
    public final float a;

    public y05(float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            wd6.i("epsY must be >= 0");
            throw null;
        }
        this.a = f;
    }
}
