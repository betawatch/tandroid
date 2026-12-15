// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ysa {
    public static final qs2 b;
    public final Context a;

    static {
        ps2 b2 = qs2.b(ysa.class);
        b2.a(lh3.b(cn7.class));
        b2.a(lh3.b(Context.class));
        b2.f = new cmd((byte) 4);
        b = b2.b();
    }

    public ysa(Context context) {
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
