// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class y43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e43 b;
    public final /* synthetic */ hy4 c;

    public /* synthetic */ y43(e43 e43Var, hy4 hy4Var, byte b) {
        this.a = b;
        this.b = e43Var;
        this.c = hy4Var;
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
                    obj = new gy4("No provider data returned", (byte) 2);
                }
                e43Var.a(obj);
                break;
            default:
                e43Var.a(obj);
                break;
        }
    }
}
