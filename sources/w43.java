// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class w43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c43 b;
    public final /* synthetic */ q05 c;

    public /* synthetic */ w43(c43 c43Var, q05 q05Var, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = q05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                c43Var.r(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new p05("No provider data returned", (byte) 2);
                }
                c43Var.r(obj);
                break;
            default:
                c43Var.r(obj);
                break;
        }
    }
}
