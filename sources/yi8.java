// default package

import android.media.metrics.LogSessionId;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yi8 {
    public static final yi8 c;
    public final String a;
    public final xi8 b;

    static {
        new yi8("");
        c = new yi8("preload");
    }

    public yi8(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new xi8() : null;
    }

    public final synchronized LogSessionId a() {
        xi8 xi8Var;
        xi8Var = this.b;
        xi8Var.getClass();
        return xi8Var.a;
    }
}
