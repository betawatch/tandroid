// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z9d {
    public static final z9d b;
    public u43 a;

    static {
        z9d z9dVar = new z9d();
        z9dVar.a = null;
        b = z9dVar;
    }

    public static u43 a(Context context) {
        u43 u43Var;
        z9d z9dVar = b;
        synchronized (z9dVar) {
            u43Var = z9dVar.a;
            if (u43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                u43Var = new u43(context, false);
                z9dVar.a = u43Var;
            }
        }
        return u43Var;
    }
}
