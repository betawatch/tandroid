// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh0 b;

    public /* synthetic */ xh0(zh0 zh0Var, byte b) {
        this.a = b;
        this.b = zh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh0 zh0Var = this.b;
        switch (b) {
            case 0:
                zh0Var.a(null, false);
                break;
            default:
                zh0Var.b(true);
                break;
        }
    }
}
