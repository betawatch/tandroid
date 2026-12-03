// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class x82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw3 b;

    public /* synthetic */ x82(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                aw3 aw3Var = bw3Var.d;
                aw3Var.requestFocus();
                ol.F3(aw3Var);
                break;
            default:
                ol.u1(bw3Var.d);
                break;
        }
    }
}
