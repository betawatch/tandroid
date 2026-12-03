// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc4 b;

    public /* synthetic */ xb4(hc4 hc4Var, byte b) {
        this.a = b;
        this.b = hc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc4 hc4Var = this.b;
        switch (b) {
            case 0:
                hc4Var.v();
                break;
            default:
                hc4Var.requestLayout();
                break;
        }
    }
}
