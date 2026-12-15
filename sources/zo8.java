// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zo8 {
    public static final zo8 c;
    public final String a;
    public final yo8 b;

    static {
        new zo8("");
        c = new zo8("preload");
    }

    public zo8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new yo8() : null;
    }

    public final synchronized LogSessionId a() {
        yo8 yo8Var;
        yo8Var = this.b;
        yo8Var.getClass();
        return yo8Var.a;
    }
}
