// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ zw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                lw0 webView = vx0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            default:
                vx0Var.w();
                break;
        }
    }
}
