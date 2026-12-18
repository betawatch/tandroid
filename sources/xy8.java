// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az8 b;

    public /* synthetic */ xy8(az8 az8Var, byte b) {
        this.a = b;
        this.b = az8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        az8 az8Var = this.b;
        switch (b) {
            case 0:
                az8Var.a(true);
                break;
            default:
                az8Var.d();
                break;
        }
    }
}
