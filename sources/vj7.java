// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vj7 {
    public static final Object b = new Object();
    public static vj7 c;
    public as2 a;

    public static vj7 c() {
        vj7 vj7Var;
        synchronized (b) {
            x1f.j("MlKitContext has not been initialized", c != null);
            vj7Var = c;
            x1f.h(vj7Var);
        }
        return vj7Var;
    }

    public static vj7 d(Context context, Executor executor) {
        vj7 vj7Var;
        synchronized (b) {
            boolean z = false;
            x1f.j("MlKitContext is already initialized", c == null);
            vj7 vj7Var2 = new vj7();
            c = vj7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList G = new t07(context, new vr9((Object) MlKitComponentDiscoveryService.class, (byte) 23), z, (byte) 16).G();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            x22 x22Var = xr2.q;
            arrayList.addAll(G);
            arrayList2.add(ir2.c(context, Context.class, new Class[0]));
            arrayList2.add(ir2.c(vj7Var2, vj7.class, new Class[0]));
            as2 as2Var = new as2(executor, arrayList, arrayList2, x22Var);
            vj7Var2.a = as2Var;
            as2Var.l(true);
            vj7Var = c;
        }
        return vj7Var;
    }

    public final Object a(Class cls) {
        x1f.j("MlKitContext has been deleted", c == this);
        x1f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
