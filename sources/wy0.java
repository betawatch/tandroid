// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;

    public /* synthetic */ wy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                hy0 webView = sz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                sz0Var.w();
                break;
        }
    }
}
