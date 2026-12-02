// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class wv0 implements WebView.FindListener {
    public final /* synthetic */ yv0 a;

    public wv0(yv0 yv0Var) {
        this.a = yv0Var;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        yv0 yv0Var = this.a;
        yv0Var.H = i;
        yv0Var.I = i2;
        Runnable runnable = yv0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
