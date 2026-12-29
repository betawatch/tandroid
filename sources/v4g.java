// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v4g {
    public static final v4g b;
    public cl0 a;

    static {
        v4g v4gVar = new v4g();
        v4gVar.a = null;
        b = v4gVar;
    }

    public static cl0 a(Context context) {
        cl0 cl0Var;
        v4g v4gVar = b;
        synchronized (v4gVar) {
            cl0Var = v4gVar.a;
            if (cl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cl0Var = new cl0(context, false);
                v4gVar.a = cl0Var;
            }
        }
        return cl0Var;
    }
}
