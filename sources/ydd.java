// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ydd {
    public static final ydd b;
    public q53 a;

    static {
        ydd yddVar = new ydd();
        yddVar.a = null;
        b = yddVar;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        ydd yddVar = b;
        synchronized (yddVar) {
            q53Var = yddVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                yddVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
