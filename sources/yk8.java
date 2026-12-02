// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class yk8 {
    public static final yk8 c;
    public final String a;
    public final xk8 b;

    static {
        new yk8("");
        c = new yk8("preload");
    }

    public yk8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new xk8() : null;
    }

    public final synchronized LogSessionId a() {
        xk8 xk8Var;
        xk8Var = this.b;
        xk8Var.getClass();
        return xk8Var.a;
    }
}
