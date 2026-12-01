// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
