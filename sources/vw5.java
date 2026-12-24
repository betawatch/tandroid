// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw5 b;
    public final /* synthetic */ rb8 c;

    public /* synthetic */ vw5(xw5 xw5Var, rb8 rb8Var, byte b) {
        this.a = b;
        this.b = xw5Var;
        this.c = rb8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rb8 rb8Var = this.c;
        xw5 xw5Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new vw5(xw5Var, rb8Var, (byte) 1));
                break;
            default:
                xw5Var.i = rb8Var.a;
                break;
        }
    }
}
