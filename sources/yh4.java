// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai4 b;

    public /* synthetic */ yh4(ai4 ai4Var, byte b) {
        this.a = b;
        this.b = ai4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai4 ai4Var = this.b;
        switch (b) {
            case 0:
                ai4Var.d();
                break;
            case 1:
                ai4Var.a();
                break;
            default:
                ai4Var.b(ai4Var.E);
                break;
        }
    }
}
