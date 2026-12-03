// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zoa {
    public static final vr2 b;
    public final Context a;

    static {
        ur2 b2 = vr2.b(zoa.class);
        b2.a(pg3.b(ok7.class));
        b2.a(pg3.b(Context.class));
        b2.f = new phd((byte) 4);
        b = b2.b();
    }

    public zoa(Context context) {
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
