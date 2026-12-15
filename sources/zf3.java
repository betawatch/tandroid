// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, zbc zbcVar, int i2, cg3 cg3Var, int i3) {
        super(i, zbcVar, i2);
        int i4;
        this.e = d37.c(i3, cg3Var.B0) ? 1 : 0;
        hs4 hs4Var = this.d;
        int i5 = hs4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = hs4Var.B) != -1) {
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
