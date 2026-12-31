// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xj7 {
    public static final Object b = new Object();
    public static xj7 c;
    public er2 a;

    public static xj7 c() {
        xj7 xj7Var;
        synchronized (b) {
            z6i.j("MlKitContext has not been initialized", c != null);
            xj7Var = c;
            z6i.h(xj7Var);
        }
        return xj7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static xj7 e(Context context, Executor executor) {
        xj7 xj7Var;
        synchronized (b) {
            z6i.j("MlKitContext is already initialized", c == null);
            xj7 xj7Var2 = new xj7();
            c = xj7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList f = new e17(context, new jt2((Object) MlKitComponentDiscoveryService.class, (byte) 26), (byte) 21).f();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            wn2 wn2Var = br2.q;
            arrayList.addAll(f);
            arrayList2.add(mq2.c(context, Context.class, new Class[0]));
            arrayList2.add(mq2.c(xj7Var2, xj7.class, new Class[0]));
            er2 er2Var = new er2(executor, arrayList, arrayList2, wn2Var);
            xj7Var2.a = er2Var;
            er2Var.k(true);
            xj7Var = c;
        }
        return xj7Var;
    }

    public final Object a(Class cls) {
        z6i.j("MlKitContext has been deleted", c == this);
        z6i.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
