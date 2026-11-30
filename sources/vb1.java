// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ vb1(wb1 wb1Var, boolean z, byte b) {
        this.a = b;
        this.b = wb1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    wb1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    wb1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
