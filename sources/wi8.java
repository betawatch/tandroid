// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wi8 {
    public final /* synthetic */ uh8 a;

    public wi8(uh8 uh8Var) {
        this.a = uh8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        pm.h3(new uh7((Object) this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        pm.h3(new ui8(this, (byte) 0));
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
        uh8 uh8Var = this.a;
        uh8Var.L = i * 1000;
        String str = uh8Var.s;
        if (str != null) {
            uh8Var.f(str);
            uh8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        uh8 uh8Var = this.a;
        boolean z = uh8Var.K;
        boolean z2 = false;
        byte b = 1;
        uh8Var.K = parseInt == 1 || parseInt == 3;
        uh8Var.a(z);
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
        if (i == 3 && uh8Var.h.getVisibility() != 4) {
            pm.i3(new ui8(this, b), 300L);
        }
        pm.h3(new qv6(this, z2, i, b));
    }
}
