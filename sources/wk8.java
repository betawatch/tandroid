// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wk8 {
    public static final wk8 c;
    public final String a;
    public final vk8 b;

    static {
        new wk8("");
        c = new wk8("preload");
    }

    public wk8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new vk8() : null;
    }

    public final synchronized LogSessionId a() {
        vk8 vk8Var;
        vk8Var = this.b;
        vk8Var.getClass();
        return vk8Var.a;
    }
}
