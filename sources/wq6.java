// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class wq6 extends lj2 {
    public final long s;

    public wq6(l93 l93Var, r93 r93Var, or4 or4Var, int i, Object obj, long j, long j2, long j3, String str) {
        super(l93Var, r93Var, 1, or4Var, i, obj, j, j2, str);
        or4Var.getClass();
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
