// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public zf3(int i, dt4 dt4Var) {
        this.a = (dt4Var.e & 1) != 0;
        this.b = g59.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zf3 zf3Var = (zf3) obj;
        return lr2.a.d(this.b, zf3Var.b).d(this.a, zf3Var.a).f();
    }
}
