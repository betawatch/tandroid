// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;

    public /* synthetic */ xn7(eo7 eo7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                hl.u1(eo7Var.l1);
                break;
            default:
                hl.F3(eo7Var.m1.getEditText());
                break;
        }
    }
}
