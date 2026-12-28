// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yl8 {
    public final /* synthetic */ xk8 a;

    public yl8(xk8 xk8Var) {
        this.a = xk8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        nm.h3(new sk7((Object) this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        nm.h3(new wl8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.N = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.M = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        xk8 xk8Var = this.a;
        xk8Var.L = i * 1000;
        String str = xk8Var.s;
        if (str != null) {
            xk8Var.f(str);
            xk8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        xk8 xk8Var = this.a;
        boolean z = xk8Var.K;
        boolean z2 = false;
        byte b = 1;
        xk8Var.K = parseInt == 1 || parseInt == 3;
        xk8Var.a(z);
        if (parseInt != 0) {
            if (parseInt != 1) {
                i = 2;
                if (parseInt == 2) {
                    i = 3;
                } else if (parseInt != 3) {
                    i = 1;
                }
            } else {
                i = 3;
            }
            z2 = true;
        } else {
            i = 4;
        }
        if (i == 3 && xk8Var.h.getVisibility() != 4) {
            nm.i3(new wl8(this, b), 300L);
        }
        nm.h3(new ey6(this, z2, i, b));
    }
}
