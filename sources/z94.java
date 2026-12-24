// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
