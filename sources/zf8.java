// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zf8 {
    public final /* synthetic */ xe8 a;

    public zf8(xe8 xe8Var) {
        this.a = xe8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        hm.c3(new rg7((Object) this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        hm.c3(new xf8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.K = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.J = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        xe8 xe8Var = this.a;
        xe8Var.I = i * 1000;
        String str = xe8Var.s;
        if (str != null) {
            xe8Var.g(str);
            xe8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        xe8 xe8Var = this.a;
        boolean z = xe8Var.H;
        boolean z2 = false;
        byte b = 1;
        xe8Var.H = parseInt == 1 || parseInt == 3;
        xe8Var.a(z);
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
        if (i == 3 && xe8Var.h.getVisibility() != 4) {
            hm.d3(new xf8(this, b), 300L);
        }
        hm.c3(new ut6(this, z2, i, b));
    }
}
