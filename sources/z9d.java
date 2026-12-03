// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class z9d {
    public static final z9d b;
    public v43 a;

    static {
        z9d z9dVar = new z9d();
        z9dVar.a = null;
        b = z9dVar;
    }

    public static v43 a(Context context) {
        v43 v43Var;
        z9d z9dVar = b;
        synchronized (z9dVar) {
            v43Var = z9dVar.a;
            if (v43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                v43Var = new v43(context, false);
                z9dVar.a = v43Var;
            }
        }
        return v43Var;
    }
}
