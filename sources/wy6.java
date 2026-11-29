// default package

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wy6 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final vz6 a;
    public sy6 b;

    public wy6(Context context, String str, oi8 oi8Var, bc9 bc9Var, bc9 bc9Var2, bc9 bc9Var3, bnf bnfVar, Bundle bundle, Bundle bundle2, xk0 xk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new vz6(this, context, str, oi8Var, bc9Var, bc9Var2, bc9Var3, bnfVar, bundle, bundle2, xk0Var);
    }
}
