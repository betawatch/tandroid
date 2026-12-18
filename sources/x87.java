// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x87 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final w97 a;
    public t87 b;

    public x87(Context context, String str, rv8 rv8Var, hp9 hp9Var, hp9 hp9Var2, hp9 hp9Var3, e4g e4gVar, Bundle bundle, Bundle bundle2, tl0 tl0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new w97(this, context, str, rv8Var, hp9Var, hp9Var2, hp9Var3, e4gVar, bundle, bundle2, tl0Var);
    }
}
