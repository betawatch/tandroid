// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ yg9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                dh9 dh9Var = eh9Var.a;
                if (dh9Var != null) {
                    dh9Var.t();
                    break;
                }
                break;
            case 1:
                eh9Var.c.a(eh9Var.r);
                ch9 ch9Var = eh9Var.d;
                ch9Var.getClass();
                ch9Var.postRunnable(new bh9(ch9Var, (byte) 1));
                eh9Var.d = null;
                break;
            default:
                eh9Var.c.q(eh9Var.y);
                break;
        }
    }
}
