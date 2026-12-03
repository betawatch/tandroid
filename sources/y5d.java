// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y5d {
    public final /* synthetic */ z5d a;

    public y5d(z5d z5dVar) {
        this.a = z5dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        ol.d3(new pzc(this, str, (byte) 15));
    }
}
