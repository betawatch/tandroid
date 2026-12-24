// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qrb b;
    public final /* synthetic */ b73 c;

    public /* synthetic */ yqb(qrb qrbVar, b73 b73Var, byte b) {
        this.a = b;
        this.b = qrbVar;
        this.c = b73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        b73 b73Var = this.c;
        qrb qrbVar = this.b;
        switch (b) {
            case 0:
                if (!qrbVar.i) {
                    qrbVar.f = b73Var;
                    qrbVar.a();
                    Runnable runnable2 = qrbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (b73Var != null) {
                    qrb.M = qrbVar.b;
                    qrb.N = b73Var;
                }
                if (!qrbVar.i) {
                    qrbVar.f = b73Var;
                    if (b73Var != null && (runnable = qrbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
