// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca6 b;

    public /* synthetic */ y96(ca6 ca6Var, byte b) {
        this.a = b;
        this.b = ca6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                ca6Var.b();
                break;
            default:
                ca6Var.c();
                break;
        }
    }
}
