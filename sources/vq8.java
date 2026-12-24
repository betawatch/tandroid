// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vq8 {
    public static final vq8 c;
    public final String a;
    public final uq8 b;

    static {
        new vq8("");
        c = new vq8("preload");
    }

    public vq8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new uq8() : null;
    }

    public final synchronized LogSessionId a() {
        uq8 uq8Var;
        uq8Var = this.b;
        uq8Var.getClass();
        return uq8Var.a;
    }
}
