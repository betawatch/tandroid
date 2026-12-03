// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx4 b;

    public /* synthetic */ yw4(bx4 bx4Var, byte b) {
        this.a = b;
        this.b = bx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bx4 bx4Var = this.b;
        switch (b) {
            case 0:
                bx4Var.dismiss();
                break;
            default:
                bx4Var.z0();
                break;
        }
    }
}
