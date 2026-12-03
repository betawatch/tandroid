// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ym9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ym9(ml9 ml9Var, int i, byte b) {
        this.a = b;
        this.b = ml9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                break;
            case 1:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                break;
            case 2:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                break;
            case 3:
                ml9Var.P();
                ml9Var.setSelection(Math.min(i, ml9Var.length()));
                break;
            default:
                ml9Var.P();
                ml9Var.setSelection(Math.max(0, Math.min(i, ml9Var.length())));
                break;
        }
    }
}
