// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah4 b;

    public /* synthetic */ vg4(ah4 ah4Var, byte b) {
        this.a = b;
        this.b = ah4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ah4 ah4Var = this.b;
        switch (b) {
            case 0:
                ah4Var.a0 = false;
                ah4Var.W = true;
                ah4Var.g();
                break;
            default:
                ah4Var.post(new vg4(ah4Var, b2));
                break;
        }
    }
}
