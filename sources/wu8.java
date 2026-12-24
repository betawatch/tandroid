// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu8 b;

    public /* synthetic */ wu8(yu8 yu8Var, byte b) {
        this.a = b;
        this.b = yu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yu8 yu8Var = this.b;
        switch (b) {
            case 0:
                yu8Var.d.a(false);
                break;
            default:
                Runnable runnable = yu8Var.L;
                yu8Var.L = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = yu8Var.M;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
