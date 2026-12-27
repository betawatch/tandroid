// default package

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y0b {
    public static final pu2 b;
    public final Context a;

    static {
        ou2 b2 = pu2.b(y0b.class);
        b2.a(wk3.b(nt7.class));
        b2.a(wk3.b(Context.class));
        b2.f = new b6f((byte) 5);
        b = b2.b();
    }

    public y0b(Context context) {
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
