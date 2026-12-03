// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba6 b;

    public /* synthetic */ x96(ba6 ba6Var, byte b) {
        this.a = b;
        this.b = ba6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                ba6Var.b();
                break;
            default:
                ba6Var.c();
                break;
        }
    }
}
