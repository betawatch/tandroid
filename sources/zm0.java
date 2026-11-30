// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn0 b;

    public /* synthetic */ zm0(dn0 dn0Var, byte b) {
        this.a = b;
        this.b = dn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dn0 dn0Var = this.b;
        switch (b) {
            case 0:
                dn0Var.dismiss();
                break;
            default:
                dn0Var.onBackPressed();
                break;
        }
    }
}
