// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class x7d {
    public static final x7d b;
    public vj0 a;

    static {
        x7d x7dVar = new x7d();
        x7dVar.a = null;
        b = x7dVar;
    }

    public static vj0 a(Context context) {
        vj0 vj0Var;
        x7d x7dVar = b;
        synchronized (x7dVar) {
            vj0Var = x7dVar.a;
            if (vj0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                vj0Var = new vj0(context, 0);
                x7dVar.a = vj0Var;
            }
        }
        return vj0Var;
    }
}
