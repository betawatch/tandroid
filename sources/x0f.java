// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class x0f {
    public static x46 a() {
        w46 w46Var = (w46) zl7.c().a(w46.class);
        sje sjeVar = w46Var.b;
        sjeVar.getClass();
        hbf hbfVar = w46Var.a;
        x46 x46Var = new x46(sjeVar, hbfVar, (Executor) w46Var.c.a.get());
        k7d k7dVar = new k7d();
        k7dVar.c = x46Var.f;
        r0e r0eVar = new r0e((byte) 8);
        r0eVar.c = x46.e();
        k7dVar.d = new u1f(r0eVar);
        ny nyVar = new ny(k7dVar, 1);
        Task task = hbfVar.e;
        gwb.c(1, new ne1(hbfVar, nyVar, wue.c, task.isSuccessful() ? (String) task.getResult() : m86.c.a(hbfVar.g), (byte) 3));
        ((AtomicInteger) ((sje) x46Var.d.get()).b).incrementAndGet();
        return x46Var;
    }
}
