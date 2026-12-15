// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wsa {
    public static final qs2 b;
    public final Context a;

    static {
        ps2 b2 = qs2.b(wsa.class);
        b2.a(lh3.b(an7.class));
        b2.a(lh3.b(Context.class));
        b2.f = new amd((byte) 4);
        b = b2.b();
    }

    public wsa(Context context) {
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
