// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm7 b;

    public /* synthetic */ vl7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                bm7Var.dismiss();
                break;
            case 1:
                bm7Var.X0(true, false);
                break;
            default:
                bm7Var.X0(true, false);
                break;
        }
    }
}
