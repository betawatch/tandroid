// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class vy6 extends el2 {
    public final long s;

    public vy6(ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(ib3Var, ob3Var, 1, ew4Var, i, obj, j, j2, str);
        ew4Var.getClass();
        this.s = j3;
    }

    public long b() {
        long j = this.s;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public boolean c() {
        throw null;
    }
}
