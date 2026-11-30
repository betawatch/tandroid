// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya5 b;

    public /* synthetic */ xa5(ya5 ya5Var, byte b) {
        this.a = b;
        this.b = ya5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ya5 ya5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = ya5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                hl.e3(new xa5(ya5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = ya5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ya5Var.b();
                break;
        }
    }
}
