// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class yz6 extends yl2 {
    public final long s;

    public yz6(ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(ec3Var, kc3Var, 1, cx4Var, i, obj, j, j2, str);
        cx4Var.getClass();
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
