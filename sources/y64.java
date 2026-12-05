// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y64 implements plb, v49 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public y64(Executor executor) {
        this.c = executor;
    }

    public final void a(ol4 ol4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(q83.class)) {
                this.a.put(q83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(q83.class)).put(ol4Var, executor);
        }
    }
}
