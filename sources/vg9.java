// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg9 b;

    public /* synthetic */ vg9(xg9 xg9Var, byte b) {
        this.a = b;
        this.b = xg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg9 xg9Var = this.b;
        switch (b) {
            case 0:
                int i = xg9Var.a;
                yg9 yg9Var = xg9Var.w;
                if (i != 0) {
                    yg9Var.onBackPressed();
                    break;
                } else {
                    yg9Var.dismiss();
                    break;
                }
            default:
                ol.F3(xg9Var.n.d);
                break;
        }
    }
}
