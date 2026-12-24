// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt8 b;

    public /* synthetic */ wt8(zt8 zt8Var, byte b) {
        this.a = b;
        this.b = zt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt8 zt8Var = this.b;
        switch (b) {
            case 0:
                zt8Var.a(true);
                break;
            default:
                zt8Var.d();
                break;
        }
    }
}
