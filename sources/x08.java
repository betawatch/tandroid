// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ Throwable c;

    public /* synthetic */ x08(y08 y08Var, Throwable th, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Throwable th = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.e = "failed: " + th.getMessage();
                break;
            default:
                y08Var.e = "benchmark failed: " + th.getMessage();
                break;
        }
    }
}
