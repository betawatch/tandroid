// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y38 implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c48 b;

    public /* synthetic */ y38(c48 c48Var, byte b) {
        this.a = b;
        this.b = c48Var;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        c48 c48Var = this.b;
        switch (b) {
            case 0:
                c48Var.c(true);
                c48Var.R.M1(null, 0, true);
                break;
            default:
                c48Var.c(true);
                c48Var.R.finishFragment();
                break;
        }
    }
}
