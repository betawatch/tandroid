// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wv8 {
    public static final wv8 c;
    public final String a;
    public final vv8 b;

    static {
        new wv8("");
        c = new wv8("preload");
    }

    public wv8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new vv8() : null;
    }

    public final synchronized LogSessionId a() {
        vv8 vv8Var;
        vv8Var = this.b;
        vv8Var.getClass();
        return vv8Var.a;
    }
}
