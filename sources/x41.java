// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d41 b;

    public /* synthetic */ x41(d41 d41Var, byte b) {
        this.a = b;
        this.b = d41Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d41 d41Var = this.b;
        switch (b) {
            case 0:
                d41Var.performHapticFeedback(3, 2);
                break;
            default:
                d41Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
