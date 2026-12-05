// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class y25 {
    public static final y25 c = new y25(false, Float.POSITIVE_INFINITY);
    public final float a;
    public final boolean b;

    public y25(boolean z, float f) {
        if (Float.isNaN(f) || f < 0.0f) {
            zf6.i("distance must be >= 0");
            throw null;
        }
        this.a = f;
        this.b = z;
    }
}
