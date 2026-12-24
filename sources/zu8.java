// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
