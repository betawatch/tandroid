// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xx0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;

    public /* synthetic */ xx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                ix0 webView = ty0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                ty0Var.w();
                break;
        }
    }
}
