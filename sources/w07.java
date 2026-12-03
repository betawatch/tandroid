// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class w07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final w17 a;
    public s07 b;

    public w07(Context context, String str, jl8 jl8Var, te9 te9Var, te9 te9Var2, te9 te9Var3, jqf jqfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new w17(this, context, str, jl8Var, te9Var, te9Var2, te9Var3, jqfVar, bundle, bundle2, wk0Var);
    }
}
