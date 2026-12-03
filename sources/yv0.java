// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv0 b;

    public /* synthetic */ yv0(zv0 zv0Var, byte b) {
        this.a = b;
        this.b = zv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv0 zv0Var = this.b;
        switch (b) {
            case 0:
                lw0 lw0Var = zv0Var.e;
                pw0 pw0Var = lw0Var.R;
                if (pw0Var != null) {
                    lw0Var.h = false;
                    pw0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                pw0 pw0Var2 = zv0Var.e.R;
                if (pw0Var2 != null) {
                    pw0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                l11.u(zv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
