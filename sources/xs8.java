// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ xs8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                bt8Var.d();
                break;
            default:
                bt8Var.f();
                break;
        }
    }
}
