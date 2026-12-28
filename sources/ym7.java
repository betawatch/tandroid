// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ym7 {
    public static final Object b = new Object();
    public static ym7 c;
    public ts2 a;

    public static ym7 c() {
        ym7 ym7Var;
        synchronized (b) {
            dvh.j("MlKitContext has not been initialized", c != null);
            ym7Var = c;
            dvh.h(ym7Var);
        }
        return ym7Var;
    }

    public static ym7 d(Context context, Executor executor) {
        ym7 ym7Var;
        synchronized (b) {
            dvh.j("MlKitContext is already initialized", c == null);
            ym7 ym7Var2 = new ym7();
            c = ym7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList H = new fj2(context, new pp6(MlKitComponentDiscoveryService.class, (byte) 24), (byte) 20).H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            jp2 jp2Var = qs2.q;
            arrayList.addAll(H);
            arrayList2.add(bs2.c(context, Context.class, new Class[0]));
            arrayList2.add(bs2.c(ym7Var2, ym7.class, new Class[0]));
            ts2 ts2Var = new ts2(executor, arrayList, arrayList2, jp2Var);
            ym7Var2.a = ts2Var;
            ts2Var.l(true);
            ym7Var = c;
        }
        return ym7Var;
    }

    public final Object a(Class cls) {
        dvh.j("MlKitContext has been deleted", c == this);
        dvh.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
