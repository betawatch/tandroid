// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv0 b;

    public /* synthetic */ xv0(yv0 yv0Var, byte b) {
        this.a = b;
        this.b = yv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv0 yv0Var = this.b;
        switch (b) {
            case 0:
                kw0 kw0Var = yv0Var.e;
                ow0 ow0Var = kw0Var.R;
                if (ow0Var != null) {
                    kw0Var.h = false;
                    ow0Var.B(false, null);
                    break;
                }
                break;
            case 1:
                ow0 ow0Var2 = yv0Var.e.R;
                if (ow0Var2 != null) {
                    ow0Var2.G(!r2.canGoBack(), !r2.canGoForward());
                    break;
                }
                break;
            default:
                k11.u(yv0Var.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }
}
