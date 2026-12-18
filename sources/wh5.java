// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wh5 extends zp {
    public final /* synthetic */ rk5 c;

    public wh5(rk5 rk5Var) {
        this.c = rk5Var;
    }

    @Override // zp
    public final int i(int i) {
        int size = this.c.f4.e.size();
        if (size <= 1 || size == 2) {
            return 6;
        }
        return (size != 3 || i == 0 || i == 1) ? 3 : 6;
    }
}
