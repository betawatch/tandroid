// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x1b {
    public static final qu2 b;
    public final Context a;

    static {
        pu2 b2 = qu2.b(x1b.class);
        b2.a(xk3.b(bu7.class));
        b2.a(xk3.b(Context.class));
        b2.f = new q7f((byte) 5);
        b = b2.b();
    }

    public x1b(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
