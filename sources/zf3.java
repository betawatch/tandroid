// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, sbc sbcVar, int i2, cg3 cg3Var, int i3) {
        super(i, sbcVar, i2);
        int i4;
        this.e = a37.c(i3, cg3Var.B0) ? 1 : 0;
        fs4 fs4Var = this.d;
        int i5 = fs4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = fs4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // fg3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((zf3) obj).f);
    }
}
