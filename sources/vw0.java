// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww0 b;

    public /* synthetic */ vw0(ww0 ww0Var, byte b) {
        this.a = b;
        this.b = ww0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ww0 ww0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = ww0Var.e;
                nx0 nx0Var = ix0Var.U;
                if (nx0Var != null) {
                    ix0Var.h = false;
                    nx0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                nx0 nx0Var2 = ww0Var.e.U;
                if (nx0Var2 != null) {
                    nx0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                l21.u(ww0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
