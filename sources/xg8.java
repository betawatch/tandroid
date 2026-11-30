// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xg8 {
    public final /* synthetic */ vf8 a;

    public xg8(vf8 vf8Var) {
        this.a = vf8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        hl.d3(new yg7((Object) this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        hl.d3(new vg8(this, (byte) 0));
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
        vf8 vf8Var = this.a;
        vf8Var.I = i * 1000;
        String str = vf8Var.s;
        if (str != null) {
            vf8Var.g(str);
            vf8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        vf8 vf8Var = this.a;
        boolean z = vf8Var.H;
        boolean z2 = false;
        byte b = 1;
        vf8Var.H = parseInt == 1 || parseInt == 3;
        vf8Var.a(z);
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
        if (i == 3 && vf8Var.h.getVisibility() != 4) {
            hl.e3(new vg8(this, b), 300L);
        }
        hl.d3(new cu6(this, z2, i, b));
    }
}
