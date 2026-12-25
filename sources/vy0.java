// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vy0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz0 b;

    public /* synthetic */ vy0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                gy0 webView = rz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                rz0Var.w();
                break;
        }
    }
}
