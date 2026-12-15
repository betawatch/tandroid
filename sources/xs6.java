// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xs6 extends bk2 {
    public final long s;

    public xs6(ca3 ca3Var, ia3 ia3Var, hs4 hs4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(ca3Var, ia3Var, 1, hs4Var, i, obj, j, j2, str);
        hs4Var.getClass();
        this.s = j3;
    }

    public long b() {
        long j = this.s;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean d() {
        throw null;
    }
}
