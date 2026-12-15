// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class z94 {
    public final sbc a;
    public final int[] b;

    public z94(sbc sbcVar, int... iArr) {
        if (iArr.length == 0) {
            zpd.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = sbcVar;
        this.b = iArr;
    }
}
