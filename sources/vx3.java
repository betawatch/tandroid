// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vx3 {
    public final /* synthetic */ wx3 a;

    public vx3(wx3 wx3Var) {
        this.a = wx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new ux3(this, (byte) 0));
        }
    }
}
