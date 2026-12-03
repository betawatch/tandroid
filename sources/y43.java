// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class y43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e43 b;
    public final /* synthetic */ gy4 c;

    public /* synthetic */ y43(e43 e43Var, gy4 gy4Var, byte b) {
        this.a = b;
        this.b = e43Var;
        this.c = gy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        e43 e43Var = this.b;
        switch (b) {
            case 0:
                e43Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new fy4("No provider data returned", (byte) 2);
                }
                e43Var.a(obj);
                break;
            default:
                e43Var.a(obj);
                break;
        }
    }
}
