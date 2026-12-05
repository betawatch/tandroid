// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vm8 {
    public static final vm8 c;
    public final String a;
    public final um8 b;

    static {
        new vm8("");
        c = new vm8("preload");
    }

    public vm8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new um8() : null;
    }

    public final synchronized LogSessionId a() {
        um8 um8Var;
        um8Var = this.b;
        um8Var.getClass();
        return um8Var.a;
    }
}
