// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;

    public /* synthetic */ v76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                n01.u(c86Var.getParentActivity(), xd6.M0(2131745875, null));
                break;
            case 1:
                c86Var.r.d.requestFocus();
                hl.F3(c86Var.r.d);
                break;
            default:
                c86Var.r.d.clearFocus();
                hl.u1(c86Var.r.d);
                break;
        }
    }
}
