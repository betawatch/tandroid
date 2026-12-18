// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wod {
    public static final wod b;
    public zk0 a;

    static {
        wod wodVar = new wod();
        wodVar.a = null;
        b = wodVar;
    }

    public static zk0 a(Context context) {
        zk0 zk0Var;
        wod wodVar = b;
        synchronized (wodVar) {
            zk0Var = wodVar.a;
            if (zk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zk0Var = new zk0(context, false);
                wodVar.a = zk0Var;
            }
        }
        return zk0Var;
    }
}
