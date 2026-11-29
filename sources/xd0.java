// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xd0 implements tb1 {
    public final wd0[] a;

    public xd0(wd0[] wd0VarArr) {
        this.a = wd0VarArr;
    }

    @Override // tb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (wd0 wd0Var : this.a) {
            lq3 lq3Var = wd0Var.f;
            if (lq3Var == null) {
                pt5.e("handle");
                throw null;
            }
            lq3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
