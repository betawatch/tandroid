// default package

import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import org.telegram.ui.h;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zv extends WebChromeClient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ zv(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                super.onHideCustomView();
                l lVar = ((h) callback).y;
                if (lVar.S != null) {
                    lVar.T.setVisibility(4);
                    lVar.T.removeView(lVar.S);
                    WebChromeClient.CustomViewCallback customViewCallback = lVar.W;
                    if (customViewCallback != null && !customViewCallback.getClass().getName().contains(".chromium.")) {
                        lVar.W.onCustomViewHidden();
                    }
                    lVar.S = null;
                    break;
                }
                break;
            default:
                super.onHideCustomView();
                px3 px3Var = (px3) callback;
                FrameLayout frameLayout = px3Var.n1;
                if (px3Var.m1 != null) {
                    px3Var.b.setVisibility(0);
                    frameLayout.setVisibility(4);
                    frameLayout.removeView(px3Var.m1);
                    WebChromeClient.CustomViewCallback customViewCallback2 = px3Var.o1;
                    if (customViewCallback2 != null && !customViewCallback2.getClass().getName().contains(".chromium.")) {
                        px3Var.o1.onCustomViewHidden();
                    }
                    px3Var.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                l lVar = ((h) callback).y;
                if (lVar.S == null) {
                    lVar.S = view;
                    lVar.W = customViewCallback;
                    pm.i3(new b1(this, (byte) 24), 100L);
                    break;
                } else {
                    customViewCallback.onCustomViewHidden();
                    break;
                }
            default:
                px3 px3Var = (px3) callback;
                FrameLayout frameLayout = px3Var.n1;
                if (px3Var.m1 == null && !px3Var.C0()) {
                    px3Var.A0();
                    px3Var.m1 = view;
                    px3Var.b.setVisibility(4);
                    frameLayout.setVisibility(0);
                    frameLayout.addView(view, g2i.c(-1.0f, -1));
                    px3Var.o1 = customViewCallback;
                    break;
                } else {
                    customViewCallback.onCustomViewHidden();
                    break;
                }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        switch (this.a) {
            case 0:
                onShowCustomView(view, customViewCallback);
                break;
            default:
                onShowCustomView(view, customViewCallback);
                break;
        }
    }
}
