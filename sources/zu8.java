// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv8 b;

    public /* synthetic */ zu8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.invalidate();
                break;
            default:
                fd9 fd9Var = cv8Var.I;
                fd9Var.getAnimatedDrawable().J(0, true, false);
                fd9Var.d();
                break;
        }
    }
}
