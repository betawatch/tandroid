// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class z94 {
    public final sec a;
    public final int[] b;

    public z94(sec secVar, int... iArr) {
        if (iArr.length == 0) {
            rtd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = secVar;
        this.b = iArr;
    }
}
