// default package

import android.webkit.WebView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
