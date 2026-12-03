// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao0 b;

    public /* synthetic */ wn0(ao0 ao0Var, byte b) {
        this.a = b;
        this.b = ao0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao0 ao0Var = this.b;
        switch (b) {
            case 0:
                ao0Var.dismiss();
                break;
            default:
                ao0Var.onBackPressed();
                break;
        }
    }
}
