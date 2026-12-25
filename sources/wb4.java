// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wb4 implements ixb, ve9 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public wb4(Executor executor) {
        this.c = executor;
    }

    public final void a(hr4 hr4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(ub3.class)) {
                this.a.put(ub3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(ub3.class)).put(hr4Var, executor);
        }
    }
}
