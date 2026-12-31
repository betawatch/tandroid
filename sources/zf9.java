// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag9 b;

    public /* synthetic */ zf9(ag9 ag9Var, byte b) {
        this.a = b;
        this.b = ag9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ag9 ag9Var = this.b;
        switch (b) {
            case 0:
                int i = ag9Var.a;
                bg9 bg9Var = ag9Var.w;
                if (i != 0) {
                    bg9Var.onBackPressed();
                    break;
                } else {
                    bg9Var.dismiss();
                    break;
                }
            default:
                pm.J3(ag9Var.n.d);
                break;
        }
    }
}
